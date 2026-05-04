package test;

import main.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ContaTest {

    Conta conta;

    @BeforeEach
    public void setUp() {
        conta = new Conta();
    }

    @Test
    public void naoDeveAtivarContaAtiva() {
        conta.setEstado(ContaEstadoAtiva.getInstance());
        Assertions.assertFalse(conta.ativar());
    }

    @Test
    public void deveEncerrarContaAtiva() {
        conta.setEstado(ContaEstadoAtiva.getInstance());
        assertTrue(conta.encerrar());
        assertEquals(ContaEstadoEncerrada.getInstance(), conta.getEstado());
    }

    @Test
    public void deveBloquearContaAtiva() {
        conta.setEstado(ContaEstadoAtiva.getInstance());
        assertTrue(conta.bloquear());
        assertEquals(ContaEstadoBloqueada.getInstance(), conta.getEstado());
    }

    @Test
    public void deveCancelarContaAtiva() {
        conta.setEstado(ContaEstadoAtiva.getInstance());
        assertTrue(conta.cancelar());
        assertEquals(ContaEstadoCancelada.getInstance(), conta.getEstado());
    }

    @Test
    public void deveInvestigarContaAtiva() {
        conta.setEstado(ContaEstadoAtiva.getInstance());
        assertTrue(conta.investigar());
        assertEquals(ContaEstadoEmAnalise.getInstance(), conta.getEstado());
    }

    @Test
    public void deveMigrarContaAtiva() {
        conta.setEstado(ContaEstadoAtiva.getInstance());
        assertTrue(conta.migrar());
        assertEquals(ContaEstadoMigrada.getInstance(), conta.getEstado());
    }

    @Test
    public void deveAtivarContaBloqueada() {
        conta.setEstado(ContaEstadoBloqueada.getInstance());
        assertTrue(conta.ativar());
        assertEquals(ContaEstadoAtiva.getInstance(), conta.getEstado());
    }

    @Test
    public void naoDeveEncerrarContaBloqueada() {
        conta.setEstado(ContaEstadoBloqueada.getInstance());
        Assertions.assertFalse(conta.encerrar());

    }

    @Test
    public void naoDeveBloquearContaBloqueada() {
        conta.setEstado(ContaEstadoBloqueada.getInstance());
        Assertions.assertFalse(conta.bloquear());
    }

    @Test
    public void deveCancelarContaBloqueada() {
        conta.setEstado(ContaEstadoBloqueada.getInstance());
        assertTrue(conta.cancelar());
        assertEquals(ContaEstadoCancelada.getInstance(), conta.getEstado());
    }

    @Test
    public void deveInvestigarContaBloqueada() {
        conta.setEstado(ContaEstadoBloqueada.getInstance());
        assertTrue(conta.investigar());
        assertEquals(ContaEstadoEmAnalise.getInstance(), conta.getEstado());
    }

    @Test
    public void naoDeveMigrarContaBloqueada() {
        conta.setEstado(ContaEstadoBloqueada.getInstance());
        Assertions.assertFalse(conta.migrar());
    }

    @Test
    public void naoDeveAtivarContaEncerrada() {
        conta.setEstado(ContaEstadoEncerrada.getInstance());
        Assertions.assertFalse(conta.ativar());
    }

    @Test
    public void naoDeveEncerrarContaEncerrada() {
        conta.setEstado(ContaEstadoEncerrada.getInstance());
        Assertions.assertFalse(conta.encerrar());
    }

    @Test
    public void naoDeveBloquearContaEncerrada() {
        conta.setEstado(ContaEstadoEncerrada.getInstance());
        Assertions.assertFalse(conta.bloquear());
    }

    @Test
    public void naoDeveCancelarContaEncerrada() {
        conta.setEstado(ContaEstadoEncerrada.getInstance());
        Assertions.assertFalse(conta.cancelar());
    }

    @Test
    public void naoDeveInvestigarContaEncerrada() {
        conta.setEstado(ContaEstadoEncerrada.getInstance());
        Assertions.assertFalse(conta.investigar());
    }

    @Test
    public void naoDeveMigrarContaEncerrada() {
        conta.setEstado(ContaEstadoEncerrada.getInstance());
        Assertions.assertFalse(conta.migrar());
    }

    @Test
    public void naoDeveAtivarContaCancelada() {
        conta.setEstado(ContaEstadoCancelada.getInstance());
        Assertions.assertFalse(conta.ativar());
    }

    @Test
    public void naoDeveEncerrarContaCancelada() {
        conta.setEstado(ContaEstadoCancelada.getInstance());
        Assertions.assertFalse(conta.encerrar());
    }

    @Test
    public void naoDeveBloquearContaCancelada() {
        conta.setEstado(ContaEstadoCancelada.getInstance());
        Assertions.assertFalse(conta.bloquear());
    }

    @Test
    public void naoDeveCancelarContaCancelada() {
        conta.setEstado(ContaEstadoCancelada.getInstance());
        Assertions.assertFalse(conta.cancelar());
    }

    @Test
    public void naoDeveInvestigarContaCancelada() {
        conta.setEstado(ContaEstadoCancelada.getInstance());
        Assertions.assertFalse(conta.investigar());
    }

    @Test
    public void naoDeveMigrarContaCancelada() {
        conta.setEstado(ContaEstadoCancelada.getInstance());
        Assertions.assertFalse(conta.migrar());
    }

    @Test
    public void naoDeveAtivarContaEmAnalise() {
        conta.setEstado(ContaEstadoEmAnalise.getInstance());
        Assertions.assertFalse(conta.ativar());
    }

    @Test
    public void naoDeveEncerrarContaEmAnalise() {
        conta.setEstado(ContaEstadoEmAnalise.getInstance());
        Assertions.assertFalse(conta.encerrar());
    }

    @Test
    public void naoDeveBloquearContaEmAnalise() {
        conta.setEstado(ContaEstadoEmAnalise.getInstance());
        Assertions.assertFalse(conta.bloquear());
    }

    @Test
    public void deveCancelarContaEmAnalise() {
        conta.setEstado(ContaEstadoEmAnalise.getInstance());
        assertTrue(conta.cancelar());
        assertEquals(ContaEstadoCancelada.getInstance(), conta.getEstado());
    }

    @Test
    public void naoDeveInvestigarContaEmAnalise() {
        conta.setEstado(ContaEstadoEmAnalise.getInstance());
        Assertions.assertFalse(conta.investigar());
    }

    @Test
    public void naoDeveMigrarContaEmAnalise() {
        conta.setEstado(ContaEstadoEmAnalise.getInstance());
        Assertions.assertFalse(conta.migrar());
    }

    @Test
    public void naoDeveAtivarContaMigrada() {
        conta.setEstado(ContaEstadoMigrada.getInstance());
        Assertions.assertFalse(conta.ativar());
    }

    @Test
    public void naoDeveEncerrarContaMigrada() {
        conta.setEstado(ContaEstadoMigrada.getInstance());
        Assertions.assertFalse(conta.encerrar());
    }

    @Test
    public void naoDeveBloquearContaMigrada() {
        conta.setEstado(ContaEstadoMigrada.getInstance());
        Assertions.assertFalse(conta.bloquear());
    }

    @Test
    public void naoDeveCancelarContaMigrada() {
        conta.setEstado(ContaEstadoMigrada.getInstance());
        Assertions.assertFalse(conta.cancelar());
    }

    @Test
    public void naoDeveInvestigarContaMigrada() {
        conta.setEstado(ContaEstadoMigrada.getInstance());
        Assertions.assertFalse(conta.investigar());
    }

    @Test
    public void naoDeveMigrarContaMigrada() {
        conta.setEstado(ContaEstadoMigrada.getInstance());
        Assertions.assertFalse(conta.migrar());
    }

}
