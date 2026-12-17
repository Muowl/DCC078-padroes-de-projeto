package padroes.factorymethod;

// interface comum para todas as operacoes de transacao
public interface ITransacao {
    String executar();
    String estornar();
}
