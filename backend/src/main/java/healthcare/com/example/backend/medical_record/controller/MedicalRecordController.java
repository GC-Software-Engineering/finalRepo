package healthcare.com.example.backend.medical_record.controller;

import healthcare.com.example.backend.medical_record.dto.MedicalRecordCreateRequest;
import healthcare.com.example.backend.medical_record.dto.MedicalRecordPredictionRequest;
import healthcare.com.example.backend.medical_record.dto.MedicalRecordResponse;
import healthcare.com.example.backend.medical_record.service.MedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/medical_records")
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    @PostMapping
    public MedicalRecordResponse create(@RequestBody MedicalRecordCreateRequest request) {
        return MedicalRecordResponse.from(medicalRecordService.create(request));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<MedicalRecordResponse>> get(@PathVariable Long userId) {
        return ResponseEntity.ok(
                medicalRecordService.findByUserId(userId)
                        .stream()
                        .map(MedicalRecordResponse::from)
                        .toList()
        );
    }

    @DeleteMapping("/{recordId}")
    public ResponseEntity<Void> delete(@PathVariable Long recordId) {
        medicalRecordService.delete(recordId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{recordId}/prediction")
    public MedicalRecordResponse updatePrediction(@PathVariable Long recordId, @RequestBody MedicalRecordPredictionRequest request) {
        return MedicalRecordResponse.from(medicalRecordService.updatePrediction(recordId, request.getPredictionJson()));
    }
}
