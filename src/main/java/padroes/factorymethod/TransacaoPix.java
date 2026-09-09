package padroes.factorymethod;

public class TransacaoPix implements ITransacao {

    // executa a transferencia instantanea
    public String executar() {
        return "Pix realizado com sucesso";
    }

    // cancela e estorna o pix para a conta de origem
    public String estornar() {
        return "Pix estornado com sucesso";
    }
}
