package healthcare.com.example.backend.user.service;

import healthcare.com.example.backend.user.dto.LoginRequest;
import healthcare.com.example.backend.user.dto.UserProfileRequest;
import healthcare.com.example.backend.user.dto.UserSignupRequest;
import healthcare.com.example.backend.user.entity.User;
import healthcare.com.example.backend.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // 회원가입
    public void signup(UserSignupRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("이미 존재하는 이메일입니다.");
        }

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .gender(request.getGender())
                .phone(request.getPhone())
                .dateOfBirth(request.getDateOfBirth())
                .accessibilityMode("default")
                .build();

        userRepository.save(user);


        System.out.println("email = " + request.getEmail());
        System.out.println("password = " + request.getPassword());
        System.out.println("name = " + request.getName());
        System.out.println("gender = " + request.getGender());
        System.out.println("phone = " + request.getPhone());
    }

    // 로그인
     public User login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("사용자 없음"));

         if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
             throw new IllegalArgumentException("비밀번호 틀림");
         }

        return user;
    }

    public User findById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    public User updateProfile(Long userId, UserProfileRequest request) {
        User user = findById(userId);

        if (request.getName() != null) user.setName(request.getName());
        if (request.getPhone() != null) user.setPhone(request.getPhone());
        if (request.getDateOfBirth() != null) user.setDateOfBirth(request.getDateOfBirth());
        if (request.getGender() != null) user.setGender(request.getGender());
        if (request.getAddress() != null) user.setAddress(request.getAddress());
        if (request.getEmergencyContact() != null) user.setEmergencyContact(request.getEmergencyContact());
        if (request.getMedicalNotes() != null) user.setMedicalNotes(request.getMedicalNotes());
        if (request.getAccessibilityMode() != null) user.setAccessibilityMode(request.getAccessibilityMode());

        return userRepository.save(user);
    }

    public void requestPasswordReset(String email) {
        userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("No account found for that email"));
    }
}
