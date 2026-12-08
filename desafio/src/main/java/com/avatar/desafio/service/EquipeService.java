package com.avatar.desafio.service;

import com.avatar.desafio.entity.Equipe;
import com.avatar.desafio.repository.EquipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.SequencedCollection;

@Service
public class EquipeService {
    @Autowired
    EquipeRepository repository;

    public Equipe criarEquipe(Equipe equipe){
        return equipe;
    }

    public Equipe buscarEquipePorId(String id){
        for(Equipe x: repository.getEquipes()){
            if(x.getTeamKey().equals(id)){
                return x;
            }
        }
        return null;
    }

    public Equipe editarEquipe(String id, Equipe equipe){
        Equipe equipe1 = buscarEquipePorId(id);
        equipe1.setLutadores(equipe.getLutadores());
        equipe1.setNome(equipe.getNome());
        equipe1.setTeamKey(equipe.getTeamKey());

        return equipe1;
    }

    public void deletarEquipe(String id){
        Equipe equipe = buscarEquipePorId(id);

        repository.getEquipes().remove(equipe);
    }
    public List<Equipe> listarEquipes(){
        return repository.getEquipes();
    }
}
