package org.example;

import java.time.LocalDateTime;

public abstract class Pagamento {

    private double valor;
    private LocalDateTime datahora;

    public Pagamento(double valor, LocalDateTime datahora) {
        this.valor = valor;
        this.datahora = datahora;
    }

    public abstract String processar();

    public void gerarRecibo() {
        System.out.println("Recibo gerado para o pagamento de: " + valor + " na data e hora: " + datahora);
        System.out.println("Atenção: Pagamento pendente de compensação bancária");
    }

    public void confirmarPagamento() {
        System.out.println("Pagamento confirmado por e-mail");
    }

    public void confirmarPagamentoSMS(String numeroCelular) {
        System.out.println("Pagamento confirmado por e-mail e SMS para " + numeroCelular);
    }

    public double getValor() {
        return valor;
    }

    public LocalDateTime getDathora() {
        return datahora;
    }
}
