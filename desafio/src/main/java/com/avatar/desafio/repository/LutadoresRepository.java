package com.avatar.desafio.repository;

import com.avatar.desafio.entity.Lutador;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LutadoresRepository {
    private List<Lutador> lutadores = new ArrayList<>();

    public void adicionarLutador(Lutador lutador) {
        lutadores.add(lutador);
    }
}
