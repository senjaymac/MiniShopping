package com.BootCampAPI.MiniShopping.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthRequestDto {

    @NotBlank(message = "Username is required!")
    @Schema(example = "Jane16")
    private String username;

    @NotBlank(message = "Password e is required")
    @Schema(example = "JND16!")
    private String password;
}
