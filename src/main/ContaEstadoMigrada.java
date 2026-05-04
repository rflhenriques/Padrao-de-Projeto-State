package main;

public class ContaEstadoMigrada extends ContaEstado {

    private ContaEstadoMigrada() {};
    private static ContaEstadoMigrada instance = new ContaEstadoMigrada();
    public static ContaEstadoMigrada getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Migrada";
    }
}
