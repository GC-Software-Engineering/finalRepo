package healthcare.com.example.backend.health_data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HealthDataRequest {
    private Long userId;
    private String date;
    private Integer steps;
    private Integer calories;
}
