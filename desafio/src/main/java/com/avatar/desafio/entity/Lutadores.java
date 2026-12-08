package com.avatar.desafio.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Lutadores {
    String nome;
    String elemento;
    Habilidades habilidades;
    Habilidades[] ordemCombate = new Habilidades[2];
}
