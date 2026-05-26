package healthcare.com.example.backend.health_data.dto;

import healthcare.com.example.backend.health_data.entity.HealthData;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class HealthDataResponse {
    private Long healthDataId;
    private Long userId;
    private String date;
    private Integer steps;
    private Integer calories;

    public static HealthDataResponse from(HealthData data) {
        return HealthDataResponse.builder()
                .healthDataId(data.getHealthDataId())
                .userId(data.getUser().getUserId())
                .date(data.getDate().toString())
                .steps(data.getSteps())
                .calories(data.getCalories())
                .build();
    }
}
