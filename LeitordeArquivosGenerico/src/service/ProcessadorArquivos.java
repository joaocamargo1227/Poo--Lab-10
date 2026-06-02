package service;

import interfaces.LeitorArquivo;

public class ProcessadorArquivos {

    public void processar(LeitorArquivo leitor, String caminho) {

        System.out.println("\n================================");
        System.out.println("Formato detectado: " + leitor.getFormato());
        System.out.println("================================");

        leitor.lerArquivo(caminho);
    }
}