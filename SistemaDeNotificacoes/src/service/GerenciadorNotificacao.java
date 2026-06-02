package service;

import interfaces.Notificavel;

public class GerenciadorNotificacao {

    public void enviar(Notificavel canal, String mensagem) {

        System.out.println("\n==============================");

        canal.enviarNotificacao(mensagem);

        System.out.println("==============================");
    }
}