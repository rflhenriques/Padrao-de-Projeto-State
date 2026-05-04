package main;

public class ContaEstadoAtiva extends ContaEstado {

    private ContaEstadoAtiva() {};
    private static ContaEstadoAtiva instance = new ContaEstadoAtiva();
    public static ContaEstadoAtiva getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Ativa";
    }

    public boolean encerrar(Conta conta) {
        conta.setEstado(ContaEstadoEncerrada.getInstance());
        return true;
    }

    public boolean bloquear(Conta conta) {
        conta.setEstado(ContaEstadoBloqueada.getInstance());
        return true;
    }

    public boolean cancelar(Conta conta) {
        conta.setEstado(ContaEstadoCancelada.getInstance());
        return true;
    }

    public boolean investigar(Conta conta) {
        conta.setEstado(ContaEstadoEmAnalise.getInstance());
        return true;
    }

    public boolean migrar(Conta conta) {
        conta.setEstado(ContaEstadoMigrada.getInstance());
        return true;
    }
}
