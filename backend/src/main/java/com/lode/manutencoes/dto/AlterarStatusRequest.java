package com.lode.manutencoes.dto;

import com.lode.manutencoes.models.StatusEquipamento;
import jakarta.validation.constraints.NotNull;

public record AlterarStatusRequest(
        @NotNull(message = "O status é obrigatório")
        StatusEquipamento status
) {
}