import interfaces.ServicoMensagem;
import servicos.*;
import java.util.Arrays;
import java.util.List;

public class AppMensagensMarketing {
    public static void main(String[] args) {
        String mensagem = "Aproveite nossa promoção especial! 50% de desconto em todos os produtos!";

        // Lista de serviços disponíveis
        List<ServicoMensagem> servicos = Arrays.asList(
                new ServicoSMS(),
                new ServicoEmail(),
                new ServicoRedesSociais(),
                new ServicoWhatsApp());

        // Enviando a mesma mensagem para todos os serviços
        System.out.println("=== SISTEMA DE MENSAGENS DE MARKETING ===");
        System.out.println("Mensagem: " + mensagem);
        System.out.println("\nEnviando para todos os canais:\n");

        servicos.forEach(servico -> servico.enviarMensagem(mensagem));

        System.out.println("\nMensagem enviada com sucesso para todos os canais!");
    }
}
