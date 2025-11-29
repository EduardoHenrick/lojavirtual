package org.example;

public class Boleto extends Pagamento {

    public Boleto(double valor, java.time.LocalDateTime datahora) {
        super(valor, datahora);
    }

    @Override
    public String processar() {
        return "Gerando código de barras para boleto...";
    }

}
