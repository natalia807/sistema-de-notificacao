import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Notificacao> notificacoes = new ArrayList<>();//Uma lista que aceita QUALQUER coisa que seja Notificacao

        notificacoes.add(new Email());
        notificacoes.add(new SMS());
        notificacoes.add(new Push());

        String mensagem = "Seu pedido foi aprovado!";

        for (Notificacao n : notificacoes) {
            n.enviar(mensagem);
        }

    }

}
