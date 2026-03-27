package fabrica;

public class FabricaSms extends FabricaNotificacao {

    @Override
    public Notificacao criarNotificacao() {
        return new NotificacaoSms();
    }
}