import estrategia.*;
import fabrica.*;
import singleton.*;

public class Main {
    public static void main(String[] args) {

        // Strategy
        ProcessadorPagamento processador = new ProcessadorPagamento();
        processador.definirEstrategia(new PagamentoPix());
        processador.executarPagamento(100);

        processador.definirEstrategia(new PagamentoCartao());
        processador.executarPagamento(250);

        // Factory Method
        FabricaNotificacao fabricaEmail = new FabricaEmail();
        fabricaEmail.enviarNotificacao("Bem-vindo");

        FabricaNotificacao fabricaSms = new FabricaSms();
        fabricaSms.enviarNotificacao("145668");

        // Singleton
        RegistroLog log1 = RegistroLog.obterInstancia();
        RegistroLog log2 = RegistroLog.obterInstancia();

        log1.registrar("Primeira mensagem");
        log2.registrar("Segunda mensagem");

        System.out.println("Mesma instância? " + (log1 == log2));
    }
}