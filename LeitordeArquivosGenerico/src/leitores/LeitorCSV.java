package leitores;

import interfaces.LeitorArquivo;

public class LeitorCSV implements LeitorArquivo {

    @Override
    public void lerArquivo(String caminhoArquivo) {

        System.out.println("Lendo arquivo CSV: " + caminhoArquivo);
        System.out.println("Colunas encontradas: Nome, Idade, Cidade");
        System.out.println("Linhas processadas com sucesso.");
    }

    @Override
    public String getFormato() {
        return "CSV";
    }
}