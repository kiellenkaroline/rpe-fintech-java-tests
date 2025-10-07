
package com.rpefintech;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;

public class PaymentProcessor {
    // mapa faturaId -> pago acumulado
    private final Map<Integer, Double> pagamentosParciais = new HashMap<>();

    public static class ResultadoPagamento {
        public final int faturaId;
        public final double valorPago;
        public final double valorDevido;
        public final double pagoAcumulado;
        public final Fatura.StatusFatura statusAntes;
        public final Fatura.StatusFatura statusDepois;
        public final double troco;

        public ResultadoPagamento(int faturaId, double valorPago, double valorDevido, double pagoAcumulado,
                                  Fatura.StatusFatura statusAntes, Fatura.StatusFatura statusDepois, double troco) {
            this.faturaId = faturaId;
            this.valorPago = valorPago;
            this.valorDevido = valorDevido;
            this.pagoAcumulado = pagoAcumulado;
            this.statusAntes = statusAntes;
            this.statusDepois = statusDepois;
            this.troco = troco;
        }
    }

    public ResultadoPagamento pagar(Fatura fatura, double valor, LocalDate dataPagamento) {
        if (fatura.getCliente().isBloqueado()) {
            throw new SecurityException("Cliente bloqueado: pagamento não permitido.");
        }

        long diasAtraso = ChronoUnit.DAYS.between(fatura.getDataVencimento(), dataPagamento);
        double valorDevido = diasAtraso > 0 ? fatura.aplicarJuroPorAtraso(diasAtraso) : fatura.getValorTotal();

        double pagoAcumulado = pagamentosParciais.getOrDefault(fatura.getId(), 0.0) + valor;

        Fatura.StatusFatura statusAntes = fatura.getStatus();
        double troco = 0.0;
        Fatura.StatusFatura statusDepois = statusAntes;

        if (pagoAcumulado >= valorDevido) {
            fatura.setStatus(Fatura.StatusFatura.PAGA);
            pagamentosParciais.remove(fatura.getId());
            troco = Math.round((pagoAcumulado - valorDevido) * 100.0) / 100.0;
            statusDepois = fatura.getStatus();
        } else {
            pagamentosParciais.put(fatura.getId(), Math.round(pagoAcumulado * 100.0) / 100.0);
        }

        return new ResultadoPagamento(fatura.getId(), Math.round(valor*100.0)/100.0,
                Math.round(valorDevido*100.0)/100.0, Math.round(pagoAcumulado*100.0)/100.0,
                statusAntes, statusDepois, troco);
    }
}
