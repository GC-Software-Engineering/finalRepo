package healthcare.com.example.backend.config;

import healthcare.com.example.backend.health_data.entity.HealthData;
import healthcare.com.example.backend.health_data.repository.HealthDataRepository;
import healthcare.com.example.backend.medical_record.entity.MedicalRecord;
import healthcare.com.example.backend.medical_record.repository.MedicalRecordRepository;
import healthcare.com.example.backend.medical_record.type.SourceType;
import healthcare.com.example.backend.user.entity.User;
import healthcare.com.example.backend.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Component
@Profile("local")
@RequiredArgsConstructor
public class LocalDataSeeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final MedicalRecordRepository medicalRecordRepository;
    private final HealthDataRepository healthDataRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.findByEmail("demo@biohealth.test").isPresent()) {
            System.out.println("[local-seed] Demo account already exists: demo@biohealth.test");
            return;
        }

        User user = userRepository.save(User.builder()
                .email("demo@biohealth.test")
                .password(passwordEncoder.encode("password123"))
                .name("Demo Patient")
                .gender("female")
                .phone("010-1234-5678")
                .dateOfBirth("1996-04-12")
                .address("Gangnam-gu, Seoul")
                .emergencyContact("Kim Guardian / 010-9999-1111")
                .medicalNotes("Penicillin allergy. Family history of hypertension.")
                .accessibilityMode("default")
                .build());

        seedMedicalRecords(user);
        seedHealthData(user);
        System.out.println("[local-seed] Demo account created: demo@biohealth.test / password123");
        System.out.println("[local-seed] Seeded 12 medical records and 14 health data entries.");
    }

    private void seedMedicalRecords(User user) {
        LocalDateTime now = LocalDateTime.now();

        List<MedicalRecord> records = List.of(
                MedicalRecord.builder()
                        .user(user)
                        .hospitalId(101L)
                        .fileName("Annual checkup - blood pressure")
                        .hospitalName("City General Hospital")
                        .hospitalAddress("123 Medical Center Dr, Seoul")
                        .visitDate("2026-05-20")
                        .department("Cardiology")
                        .diagnosisCode("I10")
                        .bodyPart("heart")
                        .treatmentDetail("Blood pressure elevated. ECG check recommended. Follow-up after 2 weeks.")
                        .dosage("Amlodipine 5mg once daily")
                        .duration("14 days")
                        .recordType("treatment")
                        .sourceType(SourceType.MANUAL)
                        .note("Blood pressure elevated. ECG check recommended. Follow-up after 2 weeks.")
                        .extractedText("Blood pressure elevated. ECG check recommended. Follow-up after 2 weeks.")
                        .predictionJson("{\"prediction_id\":\"seed-bp\",\"diseases\":[{\"name\":\"Cardiovascular Disease Risk\",\"riskLevel\":\"medium\",\"explanation\":\"Elevated blood pressure suggests cardiovascular risk monitoring is needed.\"}],\"recommendations\":{\"diet\":[\"Reduce sodium intake\",\"Eat more vegetables and whole grains\"],\"exercise\":[\"Walk 30 minutes daily\",\"Avoid intense exercise until follow-up\"],\"lifestyle\":[\"Monitor blood pressure every morning\",\"Schedule cardiology follow-up\"]},\"summary\":\"Seed prediction for blood pressure record.\"}")
                        .createdAt(now.minusDays(6))
                        .build(),
                MedicalRecord.builder()
                        .user(user)
                        .hospitalId(102L)
                        .fileName("Knee pain treatment")
                        .hospitalName("Bio Health Clinic")
                        .hospitalAddress("42 Wellness Ave, Seoul")
                        .visitDate("2026-05-18")
                        .department("Orthopedics")
                        .diagnosisCode("M25.56")
                        .bodyPart("knee")
                        .treatmentDetail("Knee pain after exercise. X-ray normal. Physical therapy and stretching recommended.")
                        .recordType("treatment")
                        .sourceType(SourceType.MANUAL)
                        .note("Knee pain after exercise. X-ray normal. Physical therapy and stretching recommended.")
                        .extractedText("Knee pain after exercise. X-ray normal. Physical therapy and stretching recommended.")
                        .createdAt(now.minusDays(8))
                        .build(),
                MedicalRecord.builder()
                        .user(user)
                        .hospitalId(103L)
                        .fileName("Vitamin D lab result.pdf")
                        .hospitalName("Seoul Lab Center")
                        .hospitalAddress("7 Lab Street, Seoul")
                        .visitDate("2026-05-14")
                        .department("Checkup")
                        .diagnosisCode("E55.9")
                        .recordType("checkup")
                        .sourceType(SourceType.OCR)
                        .note("Vitamin D low. Sleep pattern unstable. Moderate activity advised.")
                        .extractedText("Vitamin D low. Sleep pattern unstable. Moderate activity advised.")
                        .createdAt(now.minusDays(12))
                        .build(),
                MedicalRecord.builder()
                        .user(user)
                        .hospitalId(104L)
                        .fileName("Flu vaccination")
                        .hospitalName("Community Health Center")
                        .hospitalAddress("55 Public Health Rd, Seoul")
                        .visitDate("2026-04-30")
                        .department("Vaccination")
                        .vaccineName("Influenza Quadrivalent")
                        .dose(1)
                        .nextDueDate("2027-04-30")
                        .recordType("vaccination")
                        .sourceType(SourceType.MANUAL)
                        .note("Seasonal flu vaccine administered without adverse reaction.")
                        .extractedText("Seasonal flu vaccine administered without adverse reaction.")
                        .createdAt(now.minusDays(26))
                        .build(),
                MedicalRecord.builder()
                        .user(user)
                        .hospitalId(105L)
                        .fileName("Digestive care prescription")
                        .hospitalName("River Internal Medicine")
                        .hospitalAddress("88 River Rd, Seoul")
                        .visitDate("2026-04-22")
                        .department("Internal Medicine")
                        .diagnosisCode("K29.7")
                        .bodyPart("stomach")
                        .treatmentDetail("Gastritis symptoms. Medication prescribed and spicy food restriction advised.")
                        .dosage("PPI 20mg once daily")
                        .duration("10 days")
                        .recordType("treatment")
                        .sourceType(SourceType.MANUAL)
                        .note("Gastritis symptoms. Medication prescribed and spicy food restriction advised.")
                        .extractedText("Gastritis symptoms. Medication prescribed and spicy food restriction advised.")
                        .createdAt(now.minusDays(34))
                        .build(),
                MedicalRecord.builder()
                        .user(user)
                        .hospitalId(106L)
                        .fileName("Liver enzyme follow-up")
                        .hospitalName("Green Internal Medicine")
                        .hospitalAddress("17 Healthway, Seoul")
                        .visitDate("2026-04-10")
                        .department("Internal Medicine")
                        .diagnosisCode("R74.0")
                        .bodyPart("liver")
                        .treatmentDetail("ALT mildly elevated. Avoid alcohol and repeat liver function test in 1 month.")
                        .recordType("checkup")
                        .sourceType(SourceType.API)
                        .note("ALT mildly elevated. Avoid alcohol and repeat liver function test in 1 month.")
                        .extractedText("ALT mildly elevated. Avoid alcohol and repeat liver function test in 1 month.")
                        .predictionJson("{\"prediction_id\":\"seed-liver\",\"diseases\":[{\"name\":\"Liver Enzyme Elevation\",\"riskLevel\":\"low\",\"explanation\":\"Mild lab abnormality should be monitored with lifestyle adjustment.\"}],\"recommendations\":{\"diet\":[\"Avoid alcohol\",\"Reduce greasy foods\"],\"exercise\":[\"Light aerobic exercise 3 times per week\"],\"lifestyle\":[\"Repeat blood test in 1 month\",\"Review supplements with clinician\"]},\"summary\":\"Low-risk monitoring case.\"}")
                        .createdAt(now.minusDays(46))
                        .build(),
                MedicalRecord.builder()
                        .user(user)
                        .hospitalId(107L)
                        .fileName("Hearing test recommendation")
                        .hospitalName("Clear Sound ENT")
                        .hospitalAddress("21 ENT Clinic Rd, Seoul")
                        .visitDate("2026-03-28")
                        .department("ENT")
                        .diagnosisCode("H93.1")
                        .bodyPart("ears")
                        .treatmentDetail("Intermittent tinnitus. Hearing test recommended if symptoms continue.")
                        .recordType("treatment")
                        .sourceType(SourceType.MANUAL)
                        .note("Intermittent tinnitus. Hearing test recommended if symptoms continue.")
                        .extractedText("Intermittent tinnitus. Hearing test recommended if symptoms continue.")
                        .createdAt(now.minusDays(59))
                        .build(),
                MedicalRecord.builder()
                        .user(user)
                        .hospitalId(108L)
                        .fileName("Chest X-ray normal result")
                        .hospitalName("Seoul Imaging Center")
                        .hospitalAddress("30 Image St, Seoul")
                        .visitDate("2026-03-12")
                        .department("Radiology")
                        .diagnosisCode("Z01.6")
                        .bodyPart("lungs")
                        .recordType("checkup")
                        .sourceType(SourceType.OCR)
                        .note("Chest X-ray normal. No active pulmonary lesion.")
                        .extractedText("Chest X-ray normal. No active pulmonary lesion.")
                        .predictionJson("{\"prediction_id\":\"seed-lung-normal\",\"diseases\":[{\"name\":\"General Health Status\",\"riskLevel\":\"low\",\"explanation\":\"No concerning finding detected in the chest X-ray result.\"}],\"recommendations\":{\"diet\":[\"Maintain balanced meals\"],\"exercise\":[\"Continue regular walking\"],\"lifestyle\":[\"Repeat routine checkup as scheduled\"]},\"summary\":\"Normal imaging result.\"}")
                        .createdAt(now.minusDays(75))
                        .build(),
                MedicalRecord.builder()
                        .user(user)
                        .hospitalId(109L)
                        .fileName("Ankle sprain recovery")
                        .hospitalName("MoveWell Orthopedics")
                        .hospitalAddress("66 Sports Med Ave, Seoul")
                        .visitDate("2026-02-24")
                        .department("Orthopedics")
                        .diagnosisCode("S93.4")
                        .bodyPart("ankle")
                        .treatmentDetail("Previous ankle sprain improved. Balance exercise and gradual return to activity advised.")
                        .recordType("treatment")
                        .sourceType(SourceType.MANUAL)
                        .note("Previous ankle sprain improved. Balance exercise and gradual return to activity advised.")
                        .extractedText("Previous ankle sprain improved. Balance exercise and gradual return to activity advised.")
                        .createdAt(now.minusDays(91))
                        .build(),
                MedicalRecord.builder()
                        .user(user)
                        .hospitalId(110L)
                        .fileName("COVID booster vaccination")
                        .hospitalName("Community Health Center")
                        .hospitalAddress("55 Public Health Rd, Seoul")
                        .visitDate("2026-02-02")
                        .department("Vaccination")
                        .vaccineName("COVID-19 Booster")
                        .dose(4)
                        .nextDueDate("2026-08-02")
                        .recordType("vaccination")
                        .sourceType(SourceType.API)
                        .note("COVID-19 booster administered. Mild arm soreness expected.")
                        .extractedText("COVID-19 booster administered. Mild arm soreness expected.")
                        .createdAt(now.minusDays(113))
                        .build(),
                MedicalRecord.builder()
                        .user(user)
                        .hospitalId(111L)
                        .fileName("High glucose follow-up")
                        .hospitalName("Metabolic Care Clinic")
                        .hospitalAddress("9 Metabolic Rd, Seoul")
                        .visitDate("2026-01-18")
                        .department("Endocrinology")
                        .diagnosisCode("R73.9")
                        .bodyPart("pancreas")
                        .treatmentDetail("Fasting glucose elevated. HbA1c test and diet control recommended.")
                        .recordType("checkup")
                        .sourceType(SourceType.OCR)
                        .note("Fasting glucose elevated. HbA1c test and diet control recommended.")
                        .extractedText("Fasting glucose elevated. HbA1c test and diet control recommended.")
                        .predictionJson("{\"prediction_id\":\"seed-glucose\",\"diseases\":[{\"name\":\"Pre-diabetes Risk\",\"riskLevel\":\"high\",\"explanation\":\"Elevated fasting glucose requires HbA1c confirmation and lifestyle management.\"}],\"recommendations\":{\"diet\":[\"Reduce refined carbohydrates\",\"Avoid sugary drinks\",\"Increase fiber intake\"],\"exercise\":[\"Walk after meals\",\"Add resistance training twice weekly\"],\"lifestyle\":[\"Check HbA1c\",\"Track fasting glucose\"]},\"summary\":\"High-risk metabolic follow-up case.\"}")
                        .createdAt(now.minusDays(128))
                        .build(),
                MedicalRecord.builder()
                        .user(user)
                        .hospitalId(112L)
                        .fileName("Dental scaling follow-up")
                        .hospitalName("Bright Dental Clinic")
                        .hospitalAddress("41 Smile Ave, Seoul")
                        .visitDate("2026-01-05")
                        .department("Dentistry")
                        .diagnosisCode("K05.1")
                        .bodyPart("mouth")
                        .treatmentDetail("Gum inflammation improved after scaling. Follow-up in 6 months.")
                        .recordType("treatment")
                        .sourceType(SourceType.MANUAL)
                        .note("Gum inflammation improved after scaling. Follow-up in 6 months.")
                        .extractedText("Gum inflammation improved after scaling. Follow-up in 6 months.")
                        .createdAt(now.minusDays(141))
                        .build()
        );

        medicalRecordRepository.saveAll(records);
    }

    private void seedHealthData(User user) {
        LocalDate today = LocalDate.now();

        List<HealthData> entries = List.of(
                entry(user, today.minusDays(13), 5100),
                entry(user, today.minusDays(12), 11800),
                entry(user, today.minusDays(11), 2300),
                entry(user, today.minusDays(10), 9700),
                entry(user, today.minusDays(9), 13200),
                entry(user, today.minusDays(8), 6900),
                entry(user, today.minusDays(7), 7400),
                entry(user, today.minusDays(6), 6400),
                entry(user, today.minusDays(5), 8200),
                entry(user, today.minusDays(4), 9100),
                entry(user, today.minusDays(3), 4300),
                entry(user, today.minusDays(2), 10500),
                entry(user, today.minusDays(1), 7600),
                entry(user, today, 8800)
        );

        healthDataRepository.saveAll(entries);
    }

    private HealthData entry(User user, LocalDate date, int steps) {
        return HealthData.builder()
                .user(user)
                .date(date)
                .steps(steps)
                .calories(Math.round(steps * 0.04f))
                .build();
    }
}
