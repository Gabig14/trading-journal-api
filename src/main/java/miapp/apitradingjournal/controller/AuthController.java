package miapp.apitradingjournal.controller;


import jakarta.validation.Valid;
import miapp.apitradingjournal.dto.auth.AuthResponse;
import miapp.apitradingjournal.dto.auth.LoginRequest;
import miapp.apitradingjournal.dto.auth.RegisterRequest;
import miapp.apitradingjournal.entity.Enum.Rol;
import miapp.apitradingjournal.entity.User;
import miapp.apitradingjournal.repository.UserRepository;
import miapp.apitradingjournal.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository repository;
    private final JwtService service;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authenticationManager;

    public AuthController(AuthenticationManager authenticationManager, UserRepository repository, JwtService service, PasswordEncoder encoder) {
        this.authenticationManager = authenticationManager;
        this.repository = repository;
        this.service = service;
        this.encoder = encoder;
    }

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Endpoint público funcionando");
    }


    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request){

        if (repository.existsByEmail(request.getEmail())){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("El email ya está registrado");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(encoder.encode(request.getPassword()))
                .rol(Rol.USER)
                .build();

        repository.save(user);

        String token = service.generateToken(user.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(new AuthResponse(token));
    }


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        String token = service.generateToken(authentication.getName());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
