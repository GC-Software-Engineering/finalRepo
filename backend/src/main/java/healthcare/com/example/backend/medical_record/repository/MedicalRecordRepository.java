package healthcare.com.example.backend.medical_record.repository;

import healthcare.com.example.backend.medical_record.entity.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {

    List<MedicalRecord> findByUserUserId(Long userId);

    List<MedicalRecord> findByHospitalId(Long hospitalId);

}
