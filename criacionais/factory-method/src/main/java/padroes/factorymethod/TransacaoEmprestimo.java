package padroes.factorymethod;

// classe criada sem implementar itransacao para testar caso de erro
public class TransacaoEmprestimo {

    public String executar() {
        return "Emprestimo liberado";
    }

    public String estornar() {
        return "Emprestimo liquidado";
    }
}
