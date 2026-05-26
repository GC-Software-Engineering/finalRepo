package healthcare.com.example.backend.user.controller;

import healthcare.com.example.backend.user.dto.LoginRequest;
import healthcare.com.example.backend.user.dto.PasswordResetRequest;
import healthcare.com.example.backend.user.dto.PasswordResetResponse;
import healthcare.com.example.backend.user.dto.UserProfileRequest;
import healthcare.com.example.backend.user.dto.UserResponse;
import healthcare.com.example.backend.user.dto.UserSignupRequest;
import healthcare.com.example.backend.user.entity.User;
import healthcare.com.example.backend.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    private final UserService userService;

    // 회원가입
    @PostMapping("/signup")
    public String signup(@RequestBody UserSignupRequest request) {
        userService.signup(request); // 여기서 예외가 터지면 GlobalExceptionHandler가 가로채서 400 에러를 던집니다.
        return "회원가입 완료";
    }

    // 로그인
    // UserController.java 의 로그인 부분
    @PostMapping("/login")
    public UserResponse login(@RequestBody LoginRequest request) {
        User loggedInUser = userService.login(request);

        // 서버 콘솔에 실제로 어떤 숫자 ID가 로그인되었는지 확인용 로그
        System.out.println("로그인 성공 유저 DB ID: " + loggedInUser.getUserId());

        return UserResponse.from(loggedInUser);
        // 💡 이렇게 리턴하면 프론트엔드에는 { "userId": 1, "email": "...", "name": "..." } 형태로 넘어갑니다.
    }

    @GetMapping("/{userId}")
    public UserResponse getProfile(@PathVariable Long userId) {
        return UserResponse.from(userService.findById(userId));
    }

    @PatchMapping("/{userId}")
    public UserResponse updateProfile(@PathVariable Long userId, @RequestBody UserProfileRequest request) {
        return UserResponse.from(userService.updateProfile(userId, request));
    }

    @PostMapping("/password-reset")
    public PasswordResetResponse requestPasswordReset(@RequestBody PasswordResetRequest request) {
        userService.requestPasswordReset(request.getEmail());
        return new PasswordResetResponse("Password recovery request accepted. Email sending is simulated for this project.");
    }
}
