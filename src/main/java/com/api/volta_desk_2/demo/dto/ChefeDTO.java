package com.api.volta_desk_2.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ChefeDTO(
        @NotBlank String nome,
        @NotBlank @Email String email,
        @NotBlank String telefone) {
}
