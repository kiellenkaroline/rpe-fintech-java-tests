
package com.rpefintech;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

public class PaymentProcessorTest {

    private Cliente cliente;
    private PaymentProcessor processor;

    @BeforeEach
    public void setup() {
        cliente = new Cliente("Joao", "000.000.000-00", 1000.0, false);
        processor = new PaymentProcessor();
    }

    @Test
    public void pagamentoComSucessoSemAtraso() {
        Fatura fatura = new Fatura(1, cliente, 100.0, LocalDate.now());
        PaymentProcessor.ResultadoPagamento r = processor.pagar(fatura, 100.0, LocalDate.now());
        assertEquals(Fatura.StatusFatura.PAGA, fatura.getStatus());
        assertEquals(0.0, r.troco);
        assertEquals(100.0, r.valorDevido);
    }

    @Test
    public void pagamentoComTroco() {
        Fatura fatura = new Fatura(2, cliente, 80.0, LocalDate.now());
        PaymentProcessor.ResultadoPagamento r = processor.pagar(fatura, 100.0, LocalDate.now());
        assertEquals(Fatura.StatusFatura.PAGA, fatura.getStatus());
        assertEquals(20.0, r.troco);
    }

    @Test
    public void pagamentoParcialNaoQuita() {
        Fatura fatura = new Fatura(3, cliente, 200.0, LocalDate.now());
        PaymentProcessor.ResultadoPagamento r1 = processor.pagar(fatura, 50.0, LocalDate.now());
        assertEquals(Fatura.StatusFatura.PENDENTE, fatura.getStatus());
        assertEquals(50.0, r1.pagoAcumulado);

        PaymentProcessor.ResultadoPagamento r2 = processor.pagar(fatura, 100.0, LocalDate.now());
        assertEquals(Fatura.StatusFatura.PENDENTE, fatura.getStatus());
        assertEquals(150.0, r2.pagoAcumulado);
    }

    @Test
    public void pagamentoComJurosPorAtraso() {
        LocalDate venc = LocalDate.now().minusDays(5);
        Fatura fatura = new Fatura(4, cliente, 100.0, venc);
        PaymentProcessor.ResultadoPagamento r = processor.pagar(fatura, 110.0, LocalDate.now());
        assertEquals(110.0, r.valorDevido);
        assertEquals(Fatura.StatusFatura.PAGA, fatura.getStatus());
    }

    @Test
    public void naoPermitirPagamentoClienteBloqueado() {
        Cliente c2 = new Cliente("Maria", "111.111.111-11", 500.0, true);
        Fatura fatura = new Fatura(5, c2, 50.0, LocalDate.now());
        assertThrows(SecurityException.class, () -> processor.pagar(fatura, 50.0, LocalDate.now()));
    }

    @Test
    public void jurosNaoAplicadoSemAtraso() {
        LocalDate venc = LocalDate.now().plusDays(3);
        Fatura fatura = new Fatura(6, cliente, 75.0, venc);
        PaymentProcessor.ResultadoPagamento r = processor.pagar(fatura, 75.0, LocalDate.now());
        assertEquals(75.0, r.valorDevido);
        assertEquals(Fatura.StatusFatura.PAGA, fatura.getStatus());
    }
}
