package miapp.apitradingjournal.dto.auth;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Data
public class RegisterRequest {
    @NotBlank
    @Size(max = 80)
    private String name;
    @NotBlank @Email @Size(max = 120)
    private String email;

    @NotBlank @Size(min = 6,max = 120)
    private String password;

}
