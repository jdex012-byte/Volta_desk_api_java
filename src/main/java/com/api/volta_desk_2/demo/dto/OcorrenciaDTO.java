package com.api.volta_desk_2.demo.dto;

import jakarta.validation.constraints.NotBlank;

public record OcorrenciaDTO(
        @NotBlank String titulo,
        @NotBlank String descricao,
        @NotBlank String localizacao) {
}
