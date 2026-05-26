package healthcare.com.example.backend.health_data.controller;

import healthcare.com.example.backend.health_data.dto.HealthDataRequest;
import healthcare.com.example.backend.health_data.dto.HealthDataResponse;
import healthcare.com.example.backend.health_data.service.HealthDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/health-data")
public class HealthDataController {
    private final HealthDataService healthDataService;

    @GetMapping("/user/{userId}")
    public List<HealthDataResponse> getByUser(@PathVariable Long userId) {
        return healthDataService.findByUserId(userId)
                .stream()
                .map(HealthDataResponse::from)
                .toList();
    }

    @PostMapping
    public HealthDataResponse save(@RequestBody HealthDataRequest request) {
        return HealthDataResponse.from(healthDataService.save(request));
    }
}
