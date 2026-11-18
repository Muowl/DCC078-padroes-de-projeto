package padroes.facade;

public class ServicoVoo {

    public String reservar(String cliente, String destino) {
        return "Voo reservado para " + cliente + " com destino a " + destino;
    }
}
