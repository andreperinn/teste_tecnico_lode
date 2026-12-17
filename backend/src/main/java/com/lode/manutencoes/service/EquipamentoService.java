package com.lode.manutencoes.service;

import com.lode.manutencoes.dto.EquipamentoRequest;
import com.lode.manutencoes.exception.EquipamentoNaoEncontradoException;
import com.lode.manutencoes.models.Equipamento;
import com.lode.manutencoes.models.StatusEquipamento;
import com.lode.manutencoes.repository.EquipamentoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipamentoService {

    private final EquipamentoRepository repository;

    public EquipamentoService(EquipamentoRepository repository) {
        this.repository = repository;
    }

    public List<Equipamento> listar() {
        return repository.findAll(Sort.by("id"));
    }

    public Equipamento buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new EquipamentoNaoEncontradoException(id));
    }

    public Equipamento cadastrar(EquipamentoRequest dados) {
        Equipamento equipamento = new Equipamento();
        preencher(equipamento, dados);
        return repository.save(equipamento);
    }

    public Equipamento alterarStatus(Long id, StatusEquipamento novoStatus) {
        Equipamento equipamento = buscarPorId(id);
        equipamento.setStatus(novoStatus);
        return repository.save(equipamento);
    }

    public Equipamento atualizar(Long id, EquipamentoRequest dados){
        Equipamento equipamento = buscarPorId(id);
        preencher(equipamento,dados);
        return repository.save(equipamento);
    }

    public void excluir(Long id){
        Equipamento equipamento = buscarPorId(id);
        repository.delete(equipamento);
    }


    private void preencher(Equipamento equipamento, EquipamentoRequest dados) {
        equipamento.setNome(dados.nome());
        equipamento.setTipo(dados.tipo());
        equipamento.setDataInstalacao(dados.dataInstalacao());
        equipamento.setStatus(dados.status());
    }
}