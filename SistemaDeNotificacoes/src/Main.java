import interfaces.Notificavel;
import notificacoes.EmailNotificacao;
import notificacoes.PushNotificacao;
import notificacoes.SMSNotificacao;
import service.GerenciadorNotificacao;

public class Main {

    public static void main(String[] args) {

        GerenciadorNotificacao gerenciador = new GerenciadorNotificacao();

        Notificavel email = new EmailNotificacao();
        Notificavel sms = new SMSNotificacao();
        Notificavel push = new PushNotificacao();

        gerenciador.enviar(email, "Seu pedido foi aprovado!");
        gerenciador.enviar(sms, "Codigo de verificacao: 123456");
        gerenciador.enviar(push, "Voce recebeu uma nova mensagem!");
    }
}