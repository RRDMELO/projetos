package servicos;

import interfaces.ServicoMensagem;

public class ServicoRedesSociais implements ServicoMensagem {
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Publicando nas Redes Sociais: " + mensagem);
    }
}
