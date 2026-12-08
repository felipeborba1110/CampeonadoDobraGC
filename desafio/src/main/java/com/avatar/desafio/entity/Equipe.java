package com.avatar.desafio.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Equipe {
    private String nome = "pensamos depois";
    private String teamKey = "depois";
    private List<Lutadores> lutadores = new ArrayList<>();
    //https://qz489507-8080.brs.devtunnels.ms

}
