package notificacoes;

import interfaces.Notificavel;

public class EmailNotificacao implements Notificavel {

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("E-mail enviado com sucesso!");
        System.out.println("Mensagem: " + mensagem);
    }
}