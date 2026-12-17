package com.lode.manutencoes.dto;

import com.lode.manutencoes.models.StatusEquipamento;
import com.lode.manutencoes.models.TipoEquipamento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record EquipamentoRequest(
        @NotBlank(message = "O nome é obrigatório")
        String nome,
        @NotNull(message = "O tipo é obrigatório")
        TipoEquipamento tipo,
        @NotNull(message = "A data é obrigatória")
        LocalDate dataInstalacao,
        @NotNull(message = "O status é obrigatório")
        StatusEquipamento status

) {
}