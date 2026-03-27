package estrategia;

public class ProcessadorPagamento {

    private EstrategiaPagamento estrategia;

    public void definirEstrategia(EstrategiaPagamento estrategia) {
        this.estrategia = estrategia;
    }

    public void executarPagamento(double valor) {
        if (estrategia == null) {
            throw new IllegalStateException("Estratégia de pagamento não definida!");
        }
        estrategia.pagar(valor);
    }
}