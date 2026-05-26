package healthcare.com.example.backend.tools.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class HospitalResult {
    private String id;
    private String name;
    private String address;
    private String distance;
    private String phone;
    private double rating;
    private String type;
    private boolean openNow;
    private String hours;
}
