package main;

public class ContaEstadoCancelada extends ContaEstado {

    private ContaEstadoCancelada() {};
    private static ContaEstadoCancelada instance = new ContaEstadoCancelada();
    public static ContaEstadoCancelada getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Cancelada";
    }
}
