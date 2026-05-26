package healthcare.com.example.backend.tools.controller;

import healthcare.com.example.backend.tools.dto.HospitalResult;
import healthcare.com.example.backend.tools.dto.OcrRequest;
import healthcare.com.example.backend.tools.dto.OcrResponse;
import healthcare.com.example.backend.tools.dto.PredictionRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api")
public class MockIntegrationController {
    private static final List<String> SAMPLE_TEXTS = List.of(
            "Blood pressure elevated. ECG check recommended. Follow-up after 2 weeks.",
            "Vitamin D low. Sleep pattern unstable. Moderate activity advised.",
            "Knee pain after exercise. Physical therapy and stretching recommended."
    );

    @PostMapping("/ocr/simulate")
    public OcrResponse simulateOcr(@RequestBody OcrRequest request) {
        String fileName = request.getFileName() == null ? "" : request.getFileName();
        int index = Math.abs(fileName.hashCode()) % SAMPLE_TEXTS.size();
        return new OcrResponse(SAMPLE_TEXTS.get(index));
    }

    @PostMapping("/ai/predict")
    public Map<String, Object> predict(@RequestBody PredictionRequest request) {
        String text = request.getExtractedText() == null ? "" : request.getExtractedText().toLowerCase();
        String risk = text.contains("blood pressure") || text.contains("ecg") ? "medium" : "low";
        String disease = text.contains("knee") ? "Musculoskeletal strain" : text.contains("vitamin") ? "Vitamin deficiency risk" : "General health risk";

        return Map.of(
                "prediction_id", "mock-ai",
                "diseases", List.of(Map.of(
                        "name", disease,
                        "riskLevel", risk,
                        "explanation", "Mock AI analysis generated from the submitted record text."
                )),
                "recommendations", Map.of(
                        "diet", List.of("Stay hydrated", "Keep balanced meals"),
                        "exercise", List.of("Maintain light activity", "Avoid overexertion if symptoms persist"),
                        "lifestyle", List.of("Schedule follow-up if symptoms continue", "Keep medical records updated")
                ),
                "summary", "Mock AI prediction completed through backend API."
        );
    }

    @GetMapping("/hospitals/search")
    public List<HospitalResult> searchHospitals(@RequestParam String location) {
        String suffix = location == null || location.isBlank() ? "Your Area" : location;
        return List.of(
                new HospitalResult("hospital-1", "City General Hospital", "123 Medical Center Dr, " + suffix, "0.8 mi", "(555) 123-4567", 4.5, "hospital", true, "24/7 Emergency Services"),
                new HospitalResult("clinic-1", "Bio Health Clinic", "42 Wellness Ave, " + suffix, "1.7 mi", "(555) 222-8899", 4.2, "clinic", true, "09:00-18:00"),
                new HospitalResult("emergency-1", "Rapid Care Emergency Center", "9 First Aid Rd, " + suffix, "2.4 mi", "(555) 777-1212", 4.0, "emergency", true, "24/7 Emergency Services")
        );
    }
}
