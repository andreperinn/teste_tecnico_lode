package com.lode.manutencoes.service;

import com.lode.manutencoes.exception.EquipamentoNaoEncontradoException;
import com.lode.manutencoes.models.Equipamento;
import com.lode.manutencoes.models.StatusEquipamento;
import com.lode.manutencoes.repository.EquipamentoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipamentoServiceTest {

    @Mock
    private EquipamentoRepository repository;

    @InjectMocks
    private EquipamentoService service;

    @Test
    void deveAlterarStatusDoEquipamento() {
        Equipamento equipamento = new Equipamento();
        equipamento.setStatus(StatusEquipamento.OPERACIONAL);
        when(repository.findById(1L)).thenReturn(Optional.of(equipamento));
        when(repository.save(equipamento)).thenReturn(equipamento);
        Equipamento resultado = service.alterarStatus(1L, StatusEquipamento.CRITICO);
        assertEquals(StatusEquipamento.CRITICO, resultado.getStatus());
        verify(repository).save(equipamento);
    }

    @Test
    void naoDeveAlterarStatusDeEquipamentoInexistente() {
        when(repository.findById(999L)).thenReturn(Optional.empty());
        assertThrows(EquipamentoNaoEncontradoException.class,() -> service.alterarStatus(999L, StatusEquipamento.CRITICO));
        verify(repository, never()).save(any());
    }
}