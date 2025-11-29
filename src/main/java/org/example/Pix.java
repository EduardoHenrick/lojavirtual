package org.example;

import java.time.LocalDateTime;

public class Pix extends Pagamento implements Autenticavel{

    public Pix(double valor, LocalDateTime datahora) {
        super(valor, datahora);
    }

    @Override
    public String processar() {
        return "Processando transferência Pix instantânea...";
    }

    @Override
    public boolean autenticar(String senha) {
        String senhaCorreta = "1234";
        return senha.equals(senhaCorreta);
    }
}
