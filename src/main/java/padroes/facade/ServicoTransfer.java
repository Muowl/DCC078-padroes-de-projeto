package padroes.facade;

public class ServicoTransfer {

    public String agendar(String cliente, String destino) {
        return "Transfer agendado para " + cliente + " no aeroporto de " + destino;
    }
}
