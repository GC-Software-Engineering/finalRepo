package healthcare.com.example.backend.medical_record.dto;

import healthcare.com.example.backend.medical_record.entity.MedicalRecord;
import healthcare.com.example.backend.medical_record.type.SourceType;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class MedicalRecordResponse {
    private Long recordId;
    private Long userId;
    private Long hospitalId;
    private String fileName;
    private String hospitalName;
    private String hospitalAddress;
    private String visitDate;
    private String department;
    private String diagnosisCode;
    private String bodyPart;
    private String treatmentDetail;
    private String vaccineName;
    private Integer dose;
    private String nextDueDate;
    private String dosage;
    private String duration;
    private String recordType;
    private SourceType sourceType;
    private String note;
    private String extractedText;
    private String predictionJson;
    private LocalDateTime createdAt;

    public static MedicalRecordResponse from(MedicalRecord record) {
        return MedicalRecordResponse.builder()
                .recordId(record.getRecordId())
                .userId(record.getUser().getUserId())
                .hospitalId(record.getHospitalId())
                .fileName(record.getFileName())
                .hospitalName(record.getHospitalName())
                .hospitalAddress(record.getHospitalAddress())
                .visitDate(record.getVisitDate())
                .department(record.getDepartment())
                .diagnosisCode(record.getDiagnosisCode())
                .bodyPart(record.getBodyPart())
                .treatmentDetail(record.getTreatmentDetail())
                .vaccineName(record.getVaccineName())
                .dose(record.getDose())
                .nextDueDate(record.getNextDueDate())
                .dosage(record.getDosage())
                .duration(record.getDuration())
                .recordType(record.getRecordType())
                .sourceType(record.getSourceType())
                .note(record.getNote())
                .extractedText(record.getExtractedText())
                .predictionJson(record.getPredictionJson())
                .createdAt(record.getCreatedAt())
                .build();
    }
}
