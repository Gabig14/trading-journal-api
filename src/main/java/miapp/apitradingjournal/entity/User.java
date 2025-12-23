package miapp.apitradingjournal.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import miapp.apitradingjournal.entity.Enum.Rol;

import java.time.LocalDateTime;

@Entity
@Table(name = "users",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_users_email", columnNames = "email")
    }
    )
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false, length = 50)
    private String name;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no tiene un formato valido")
    @Column(nullable = false, length = 50)
    private String email;

    @NotBlank(message = "La contraseña es obligatorio")
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private Rol rol;

    @Column(nullable = false, updatable = false)
    private LocalDateTime creadteeAt;
    @Column(nullable = false)
    private LocalDateTime updateeAt;

    @PrePersist
    public void prePersist(){
        this.creadteeAt = LocalDateTime.now();
        this.updateeAt = creadteeAt;
        if (this.rol == null){
            this.rol = Rol.USER;
        }
    }

    @PreUpdate
    public void preUpdate(){
        this.updateeAt = LocalDateTime.now();
    }

}
