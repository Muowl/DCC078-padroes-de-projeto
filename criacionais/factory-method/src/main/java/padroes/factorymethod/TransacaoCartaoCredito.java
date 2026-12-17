package padroes.factorymethod;

public class TransacaoCartaoCredito implements ITransacao {

    public String executar() {
        return "Pagamento no cartao de credito aprovado";
    }

    public String estornar() {
        return "Pagamento no cartao de credito estornado";
    }
}
