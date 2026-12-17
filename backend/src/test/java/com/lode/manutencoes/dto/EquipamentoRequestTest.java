package com.lode.manutencoes.dto;

import com.lode.manutencoes.models.StatusEquipamento;
import com.lode.manutencoes.models.TipoEquipamento;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EquipamentoRequestTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void naoDeveAceitarEquipamentoSemNome() {
        EquipamentoRequest dados = new EquipamentoRequest(
                "", TipoEquipamento.BOMBA, LocalDate.of(2026, 1, 15), StatusEquipamento.OPERACIONAL);
        Set<ConstraintViolation<EquipamentoRequest>> erros = validator.validate(dados);
        assertEquals(1, erros.size());
        assertEquals("O nome é obrigatório", erros.iterator().next().getMessage());
    }

    @Test
    void deveAceitarEquipamentoComNome() {
        EquipamentoRequest dados = new EquipamentoRequest(
                "Bomba 01", TipoEquipamento.BOMBA, LocalDate.of(2026, 1, 15), StatusEquipamento.OPERACIONAL);
        Set<ConstraintViolation<EquipamentoRequest>> erros = validator.validate(dados);
        assertTrue(erros.isEmpty());
    }
}