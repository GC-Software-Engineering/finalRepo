package healthcare.com.example.backend.user.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserProfileRequest {
    private String name;
    private String phone;
    private String dateOfBirth;
    private String gender;
    private String address;
    private String emergencyContact;
    private String medicalNotes;
    private String accessibilityMode;
}
