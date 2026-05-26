package healthcare.com.example.backend.health_data.service;

import healthcare.com.example.backend.health_data.dto.HealthDataRequest;
import healthcare.com.example.backend.health_data.entity.HealthData;
import healthcare.com.example.backend.health_data.repository.HealthDataRepository;
import healthcare.com.example.backend.user.entity.User;
import healthcare.com.example.backend.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HealthDataService {
    private final HealthDataRepository healthDataRepository;
    private final UserRepository userRepository;

    public List<HealthData> findByUserId(Long userId) {
        return healthDataRepository.findByUserUserIdOrderByDateAsc(userId);
    }

    public HealthData save(HealthDataRequest request) {
        User user = userRepository.findByUserId(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        LocalDate date = LocalDate.parse(request.getDate());
        int steps = request.getSteps() == null ? 0 : request.getSteps();
        int calories = request.getCalories() == null ? Math.round(steps * 0.04f) : request.getCalories();

        HealthData data = healthDataRepository.findByUserUserIdAndDate(request.getUserId(), date)
                .orElseGet(() -> HealthData.builder().user(user).date(date).build());

        data.setSteps(steps);
        data.setCalories(calories);
        return healthDataRepository.save(data);
    }
}
