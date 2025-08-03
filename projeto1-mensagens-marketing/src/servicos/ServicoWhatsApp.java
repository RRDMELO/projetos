package servicos;

import interfaces.ServicoMensagem;

public class ServicoWhatsApp implements ServicoMensagem {
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Enviando pelo WhatsApp: " + mensagem);
    }
}
