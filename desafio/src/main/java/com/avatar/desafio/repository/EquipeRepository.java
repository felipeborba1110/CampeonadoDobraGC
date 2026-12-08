package com.avatar.desafio.repository;

import com.avatar.desafio.entity.Equipe;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EquipeRepository {

    private List<Equipe> equipes = new ArrayList<>();

    public void adicionarEquipe(Equipe equipe) {
        equipes.add(equipe);
    }

    public void removerEquipe(Equipe equipe){
        equipes.remove(equipe);
    }

    public List<Equipe> getEquipes(){
        return List.copyOf(equipes);
    }

}
