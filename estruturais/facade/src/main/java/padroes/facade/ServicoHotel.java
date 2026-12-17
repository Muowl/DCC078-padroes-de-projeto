package padroes.facade;

public class ServicoHotel {

    public String reservar(String cliente, String destino, int noites) {
        return "Hotel reservado para " + cliente + " em " + destino + " por " + noites + " noites";
    }
}
