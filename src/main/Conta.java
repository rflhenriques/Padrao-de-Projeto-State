package main;

public class Conta {

    private String titular;
    private ContaEstado estado;

    public Conta() {
        this.estado = ContaEstadoAtiva.getInstance();
    }

    public void setEstado(ContaEstado estado) {
        this.estado = estado;
    }

    public boolean ativar() {
        return estado.ativar(this);
    }

    public boolean encerrar() {
        return estado.encerrar(this);
    }

    public boolean bloquear() {
        return estado.bloquear(this);
    }

    public boolean cancelar() {
        return estado.cancelar(this);
    }

    public boolean investigar() {
        return estado.investigar(this);
    }

    public boolean migrar() {
        return estado.migrar(this);
    }

    public String getNomeEstado() {
        return estado.getEstado();
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public ContaEstado getEstado() {
        return estado;
    }
}
