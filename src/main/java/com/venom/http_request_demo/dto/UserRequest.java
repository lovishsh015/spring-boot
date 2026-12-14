package com.venom.http_request_demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequest {

    @NotBlank(message = "Name must not be empty")
    @Size(min = 2, max = 50, message = "Name must be between 2 to 50 characters")
    @Schema(description = "User should enter full name here", example = "Lovish Sharma")
    private String name;

    @Min(value = 2, message = "Age must be greater than 1")
    @Max(value = 70, message = "Age must not exceed 70")
    private int age;
}
