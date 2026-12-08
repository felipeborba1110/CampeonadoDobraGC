package com.avatar.desafio.repository;

import com.avatar.desafio.entity.Lutador;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LutadorRepository {
    private List<Lutador> lutadores = new ArrayList<>();

    public List<Lutador> getLutadores(){
        return List.copyOf(lutadores);
    }

    public void adicionarLutador(Lutador lutador) {
        lutadores.add(lutador);
    }

    public void removerLutador(Lutador lutador){
        lutadores.remove(lutador);
    }

    public void editarLutador(Lutador lutador, Lutador novoLutador){
        lutadores.set(lutadores.indexOf(lutador),novoLutador);
    }
}
