package com.api.volta_desk_2.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MotoDTO(
        @NotBlank String placa,
        @NotBlank String modelo,
        @NotNull Integer ano,
        Boolean disponivel) {
}
