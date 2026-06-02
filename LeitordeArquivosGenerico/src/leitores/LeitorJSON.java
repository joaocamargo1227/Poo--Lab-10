package leitores;

import interfaces.LeitorArquivo;

public class LeitorJSON implements LeitorArquivo {

    @Override
    public void lerArquivo(String caminhoArquivo) {

        System.out.println("Lendo arquivo JSON: " + caminhoArquivo);
        System.out.println("Dados convertidos para objetos Java.");
    }

    @Override
    public String getFormato() {
        return "JSON";
    }
}