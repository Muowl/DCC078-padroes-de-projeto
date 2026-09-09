package padroes.factorymethod;

public class TransacaoFactory {

    public static ITransacao obterTransacao(String transacao) {
        Class classe = null;
        Object objeto = null;
        try {
            // busca a classe correspondente pelo nome via reflexao
            classe = Class.forName("padroes.factorymethod.Transacao" + transacao);
            objeto = classe.getDeclaredConstructor().newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Transação inexistente");
        }
        // verifica se a classe realmente implementa a interface esperada
        if (!(objeto instanceof ITransacao)) {
            throw new IllegalArgumentException("Transação inválida");
        }
        return (ITransacao) objeto;
    }
}
