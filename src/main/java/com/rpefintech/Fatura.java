
package com.rpefintech;

import java.time.LocalDate;

public class Fatura {
    public enum StatusFatura { PENDENTE, PAGA, ATRASADA }

    private final int id;
    private final Cliente cliente;
    private final double valorTotal;
    private final LocalDate dataVencimento;
    private StatusFatura status;
    private final double jurosMoraPercent = 0.02; // 2% per day

    public Fatura(int id, Cliente cliente, double valorTotal, LocalDate dataVencimento) {
        this.id = id;
        this.cliente = cliente;
        this.valorTotal = valorTotal;
        this.dataVencimento = dataVencimento;
        this.status = StatusFatura.PENDENTE;
    }

    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public double getValorTotal() { return valorTotal; }
    public LocalDate getDataVencimento() { return dataVencimento; }
    public StatusFatura getStatus() { return status; }
    public void setStatus(StatusFatura status) { this.status = status; }

    public double aplicarJuroPorAtraso(long diasAtraso) {
        if (diasAtraso <= 0) return valorTotal;
        double juros = valorTotal * (jurosMoraPercent * diasAtraso);
        return Math.round((valorTotal + juros) * 100.0) / 100.0;
    }
}
