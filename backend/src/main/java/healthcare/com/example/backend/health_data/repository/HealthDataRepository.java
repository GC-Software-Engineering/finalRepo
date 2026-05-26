package healthcare.com.example.backend.health_data.repository;

import healthcare.com.example.backend.health_data.entity.HealthData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface HealthDataRepository extends JpaRepository<HealthData, Long> {
    List<HealthData> findByUserUserIdOrderByDateAsc(Long userId);
    Optional<HealthData> findByUserUserIdAndDate(Long userId, LocalDate date);
}
