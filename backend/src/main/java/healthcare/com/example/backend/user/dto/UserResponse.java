package healthcare.com.example.backend.user.dto;

import healthcare.com.example.backend.user.entity.User;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UserResponse {
    private Long userId;
    private String email;
    private String name;
    private String gender;
    private String phone;
    private String dateOfBirth;
    private String address;
    private String emergencyContact;
    private String medicalNotes;
    private String accessibilityMode;

    public static UserResponse from(User user) {
        return UserResponse.builder()
                .userId(user.getUserId())
                .email(user.getEmail())
                .name(user.getName())
                .gender(user.getGender())
                .phone(user.getPhone())
                .dateOfBirth(user.getDateOfBirth())
                .address(user.getAddress())
                .emergencyContact(user.getEmergencyContact())
                .medicalNotes(user.getMedicalNotes())
                .accessibilityMode(user.getAccessibilityMode())
                .build();
    }
}
