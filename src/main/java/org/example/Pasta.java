package org.example;

import java.util.ArrayList;
import java.util.List;

public class Pasta implements ComponenteArquivo {
    private String nome;
    private List<ComponenteArquivo> componentes = new ArrayList<>();

    public Pasta(String nome) {
        this.nome = nome;
    }

    public void adicionar(ComponenteArquivo componente) {
        componentes.add(componente);
    }

    @Override
    public int getTamanho() {
        int tamanhoTotal = 0;
        for (ComponenteArquivo comp : componentes) {
            tamanhoTotal += comp.getTamanho();
        }
        return tamanhoTotal;
    }

    @Override
    public String getNome() {
        return nome;
    }
}