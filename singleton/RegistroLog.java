package singleton;

public class RegistroLog {

    private static RegistroLog instancia;

    private RegistroLog() {}

    public static RegistroLog obterInstancia() {
        if (instancia == null) {
            instancia = new RegistroLog();
        }
        return instancia;
    }

    public void registrar(String mensagem) {
        System.out.println("[LOG] " + mensagem);
    }
}