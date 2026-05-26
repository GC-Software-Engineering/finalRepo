package healthcare.com.example.backend.user.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserSignupRequest {

    private String email;

    private String password;

    private String name;

    private String gender;

    private String phone;

    private String dateOfBirth;
}
