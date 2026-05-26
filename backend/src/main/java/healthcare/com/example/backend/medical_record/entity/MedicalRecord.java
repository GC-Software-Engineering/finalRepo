package healthcare.com.example.backend.medical_record.entity;

import healthcare.com.example.backend.medical_record.type.SourceType;
import healthcare.com.example.backend.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "medical_record")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recordId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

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

    @Column(nullable = false)
    private String recordType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SourceType sourceType;

    @Column(columnDefinition = "TEXT")
    private String note;

    @Column(columnDefinition = "TEXT")
    private String extractedText;

    @Column(columnDefinition = "TEXT")
    private String predictionJson;

    private LocalDateTime createdAt;
}
