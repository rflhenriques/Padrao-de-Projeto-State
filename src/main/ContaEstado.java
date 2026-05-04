package main;

public abstract class ContaEstado {

    public abstract String getEstado();

    public boolean ativar(Conta conta) {
        return false;
    }

    public boolean encerrar(Conta conta) {
        return false;
    }

    public boolean bloquear(Conta conta) {
        return false;
    }

    public boolean cancelar(Conta conta) {
        return false;
    }

    public boolean investigar(Conta conta) {
        return false;
    }

    public boolean migrar(Conta conta) {
        return false;
    }

}
