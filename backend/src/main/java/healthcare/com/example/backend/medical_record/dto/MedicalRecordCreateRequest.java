package healthcare.com.example.backend.medical_record.dto;

import healthcare.com.example.backend.medical_record.type.SourceType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MedicalRecordCreateRequest {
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
}
