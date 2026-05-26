package healthcare.com.example.backend.health_data.entity;

import healthcare.com.example.backend.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "health_data")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HealthData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long healthDataId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private LocalDate date;
    private Integer steps;
    private Integer calories;
}
