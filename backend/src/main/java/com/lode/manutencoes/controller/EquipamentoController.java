package com.lode.manutencoes.controller;

import com.lode.manutencoes.dto.AlterarStatusRequest;
import com.lode.manutencoes.dto.EquipamentoRequest;
import com.lode.manutencoes.models.Equipamento;
import com.lode.manutencoes.service.EquipamentoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipamentos")
@CrossOrigin(origins = "http://localhost:5173")
public class EquipamentoController {

    private final EquipamentoService service;

    public EquipamentoController(EquipamentoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Equipamento> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Equipamento buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Equipamento cadastrar(@RequestBody @Valid EquipamentoRequest dados) {
        return service.cadastrar(dados);
    }

    @PatchMapping("/{id}/status")
    public Equipamento alterarStatus(@PathVariable Long id, @RequestBody @Valid AlterarStatusRequest dados) {
        return service.alterarStatus(id, dados.status());
    }

    @PutMapping("/{id}")
    public Equipamento atualizar(@PathVariable Long id,@RequestBody @Valid EquipamentoRequest dados){
        return service.atualizar(id,dados);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void  deletar (@PathVariable Long id){
        service.excluir(id);
    }
}