package miapp.apitradingjournal.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "strategies")
@Getter
@Setter
@NoArgsConstructor
public class Strategy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false,
                foreignKey = @ForeignKey(name = "fk_strategies_user"))
    private User user;

    @Column(nullable = false, length = 80)
    private String name;

    @Column(length = 20)
    private String timeFrame;

    @Column(columnDefinition = "text")
    private String description;

}
