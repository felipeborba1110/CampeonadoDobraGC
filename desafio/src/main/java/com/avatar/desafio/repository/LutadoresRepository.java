package com.avatar.desafio.repository;

import com.avatar.desafio.entity.Lutadores;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LutadoresRepository {
    private List<Lutadores> lutadores = new ArrayList<>();

    public void adicionarLutador(Lutadores lutador) {
        lutadores.add(lutador);
    }
}
