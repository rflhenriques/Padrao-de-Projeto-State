package main;

public class ContaEstadoEmAnalise extends ContaEstado {

    private ContaEstadoEmAnalise() {};
    private static ContaEstadoEmAnalise instance = new ContaEstadoEmAnalise();
    public static ContaEstadoEmAnalise getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Em Análise";
    }

    public boolean cancelar(Conta conta) {
        conta.setEstado(ContaEstadoCancelada.getInstance());
        return true;
    }
}
