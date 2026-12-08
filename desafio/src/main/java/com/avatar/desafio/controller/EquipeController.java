package com.avatar.desafio.controller;

import com.avatar.desafio.entity.Equipe;
import com.avatar.desafio.service.EquipeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class    EquipeController {
    private final EquipeService equipeService = null;

    @PostMapping("/equipes")
    public Equipe criarEquipe(@RequestBody Equipe equipe){
        return equipeService.criarEquipe(equipe);
    }

    @PutMapping("/equipes")
    public Equipe editarEquipe(@PathVariable String id, @RequestBody Equipe novaEquipe){
        return equipeService.editarEquipe(id,novaEquipe);
    }

    @GetMapping("/equipes{id}")
    public Equipe buscarEquipe(@PathVariable String id){
        return equipeService.buscarEquipePorId(id);
    }

    @DeleteMapping("/equipes/{id}")
    public void deletarEquipe(@PathVariable String id){
        equipeService.deletarEquipe(id);
    }

    @GetMapping("/equipes")
    public List<Equipe> listarEquipe() {return equipeService.listarEquipes();}
}
