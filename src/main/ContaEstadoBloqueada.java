package main;

public class ContaEstadoBloqueada extends ContaEstado {

    private ContaEstadoBloqueada() {};
    private static ContaEstadoBloqueada instance = new ContaEstadoBloqueada();
    public static ContaEstadoBloqueada getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Bloqueada";
    }

    public boolean ativar(Conta conta) {
        conta.setEstado(ContaEstadoAtiva.getInstance());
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
}
