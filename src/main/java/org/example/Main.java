package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Pagamento> contas = new ArrayList<>();
        contas.add(new Pix(100.0, java.time.LocalDateTime.now()));
        contas.add(new Boleto(250.0, java.time.LocalDateTime.now()));
        contas.add(new CartaoCredito(500.0, java.time.LocalDateTime.now()));

        for (Pagamento pagamento : contas) {
            if (pagamento instanceof Autenticavel a) {
                boolean autenticado = a.autenticar("1234");

                if (autenticado) {
                    System.out.println(pagamento.processar());
                    pagamento.gerarRecibo();
                } else {
                    System.out.println("Falha na autenticação!");
                }
            } else {
                System.out.println(pagamento.processar());
                pagamento.gerarRecibo();
            }
            pagamento.confirmarPagamento();
        }
    }
}