package com.demo.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    private Long userId;

    @NonNull
    @Size(min = 2,message = "Username must be at least 4 characters long")
    private String userName;

    @NonNull
    private String userAddress;

    @NonNull
    private String userAge;

    @NonNull
    @Pattern(regexp = "^[2-9]{1}[0-9]{11}$", message = "Invalid Aadhaar number")
    @Size(min = 12,max = 12)
    private String aadhaarCardNo;

    @NonNull
    @Pattern(regexp = "[A-Z]{5}[0-9]{4}[A-Z]{1}", message = "Invalid PAN number")
    @Size(min = 10,max = 10)
    private String panCardNo;
}
