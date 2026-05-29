package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CompositeTest {

    @Test
    public void testTamanhoTotalPasta() {
        ComponenteArquivo arquivo1 = new Arquivo("texto.txt", 10);
        ComponenteArquivo arquivo2 = new Arquivo("foto.png", 50);

        Pasta pastaImagens = new Pasta("Imagens");
        pastaImagens.adicionar(arquivo2);

        Pasta pastaRaiz = new Pasta("Raiz");
        pastaRaiz.adicionar(arquivo1);
        pastaRaiz.adicionar(pastaImagens);

        assertEquals(60, pastaRaiz.getTamanho());
    }
}