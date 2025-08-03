package servicos;

import interfaces.ServicoMensagem;

public class ServicoEmail implements ServicoMensagem {
    private String emailRemetente = "Marketing@teste.com";

    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Enviando E-mail de " + emailRemetente + ": " + mensagem);
    }
}
