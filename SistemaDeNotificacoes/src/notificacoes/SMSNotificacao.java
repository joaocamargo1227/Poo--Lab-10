package notificacoes;

import interfaces.Notificavel;

public class SMSNotificacao implements Notificavel {

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("SMS enviado com sucesso!");
        System.out.println("Mensagem: " + mensagem);
    }
}