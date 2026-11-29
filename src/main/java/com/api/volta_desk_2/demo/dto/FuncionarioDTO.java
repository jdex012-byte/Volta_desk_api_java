package com.api.volta_desk_2.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record FuncionarioDTO(
        @NotBlank String nome,
        @NotBlank String matricula,
        @NotBlank String especialidade,
        @NotNull Long chefeId) {
}
