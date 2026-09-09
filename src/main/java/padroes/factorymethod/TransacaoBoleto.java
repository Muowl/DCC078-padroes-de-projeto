package padroes.factorymethod;

public class TransacaoBoleto implements ITransacao {

    public String executar() {
        return "Boleto compensado com sucesso";
    }

    public String estornar() {
        return "Boleto estornado com sucesso";
    }
}
