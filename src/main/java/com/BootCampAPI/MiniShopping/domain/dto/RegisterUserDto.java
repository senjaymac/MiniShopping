package com.BootCampAPI.MiniShopping.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterUserDto {

    @NotBlank(message = "First name is required")
    @Schema(example = "Jane")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Schema(example = "Doe")
    private String lastName;

    @NotBlank(message = "Username is required!")
    @Schema(example = "Jane16")
    private String username;

    @NotBlank(message = "Password e is required")
    @Schema(example = "JND16!")
    private String password;

    @NotBlank(message = "E-mail is required")
    @Schema(example = "JaneDoe16@gmail.com")
    private String email;

}
