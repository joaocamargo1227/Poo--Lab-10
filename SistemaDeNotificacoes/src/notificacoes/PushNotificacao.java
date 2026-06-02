package notificacoes;

import interfaces.Notificavel;

public class PushNotificacao implements Notificavel {

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Notificacao Push enviada com sucesso!");
        System.out.println("Mensagem: " + mensagem);
    }
}