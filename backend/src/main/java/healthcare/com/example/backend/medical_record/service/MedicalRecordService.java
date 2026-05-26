package healthcare.com.example.backend.medical_record.service;

import healthcare.com.example.backend.medical_record.dto.MedicalRecordCreateRequest;
import healthcare.com.example.backend.medical_record.entity.MedicalRecord;
import healthcare.com.example.backend.medical_record.repository.MedicalRecordRepository;
import healthcare.com.example.backend.user.entity.User;
import healthcare.com.example.backend.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final UserRepository userRepository;

    public MedicalRecord create(MedicalRecordCreateRequest request) {
        User user = userRepository.findByUserId(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        MedicalRecord record = MedicalRecord.builder()
                .user(user)
                .hospitalId(request.getHospitalId())
                .fileName(request.getFileName())
                .hospitalName(request.getHospitalName())
                .hospitalAddress(request.getHospitalAddress())
                .visitDate(request.getVisitDate())
                .department(request.getDepartment())
                .diagnosisCode(request.getDiagnosisCode())
                .bodyPart(request.getBodyPart())
                .treatmentDetail(request.getTreatmentDetail())
                .vaccineName(request.getVaccineName())
                .dose(request.getDose())
                .nextDueDate(request.getNextDueDate())
                .dosage(request.getDosage())
                .duration(request.getDuration())
                .recordType(request.getRecordType())
                .sourceType(request.getSourceType())
                .note(request.getNote())
                .extractedText(request.getExtractedText())
                .predictionJson(request.getPredictionJson())
                .createdAt(LocalDateTime.now())
                .build();

        return medicalRecordRepository.save(record);
    }

    public List<MedicalRecord> findByUserId(Long userId) {
        return medicalRecordRepository.findByUserUserId(userId);
    }

    public void delete(Long recordId) {
        if (!medicalRecordRepository.existsById(recordId)) {
            throw new IllegalArgumentException("Medical record not found");
        }
        medicalRecordRepository.deleteById(recordId);
    }

    public MedicalRecord updatePrediction(Long recordId, String predictionJson) {
        MedicalRecord record = medicalRecordRepository.findById(recordId)
                .orElseThrow(() -> new IllegalArgumentException("Medical record not found"));
        record.setPredictionJson(predictionJson);
        return medicalRecordRepository.save(record);
    }
}
