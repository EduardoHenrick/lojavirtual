package org.example;

public class CartaoCredito extends Pagamento implements Autenticavel{

    public String numeroCartao;

    public CartaoCredito(double valor, java.time.LocalDateTime datahora) {
        super(valor, datahora);
    }

    @Override
    public String processar() {
        return "Validando limite do cartão "+numeroCartao+"... Pagamento autorizado!";
    }


    @Override
    public boolean autenticar(String senha) {
        String senhaCorreta = "1234";
        return senha.equals(senhaCorreta);
    }
}
