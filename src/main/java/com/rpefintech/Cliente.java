
package com.rpefintech;

public class Cliente {
    private String nome;
    private String cpf;
    private double limiteCredito;
    private boolean bloqueado;

    public Cliente(String nome, String cpf, double limiteCredito, boolean bloqueado) {
        this.nome = nome;
        this.cpf = cpf;
        this.limiteCredito = limiteCredito;
        this.bloqueado = bloqueado;
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public double getLimiteCredito() { return limiteCredito; }
    public boolean isBloqueado() { return bloqueado; }

    public void setBloqueado(boolean bloqueado) { this.bloqueado = bloqueado; }
}
