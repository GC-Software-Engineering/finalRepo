package healthcare.com.example.backend; // 패키지 경로 확인

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler { // 대문자 클래스 이름을 GlobalExceptionHandler로 변경!

    // IllegalArgumentException이 발생하면 이 메서드가 가로챕니다.
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException e) {
        // 에러 메시지("이미 존재하는 이메일입니다." 등)와 함께 400 Bad Request 상태 코드를 반환합니다.
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}