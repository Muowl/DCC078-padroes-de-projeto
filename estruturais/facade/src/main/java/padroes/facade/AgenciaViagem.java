package padroes.facade;

import java.util.List;

public class AgenciaViagem {

    private final ServicoVoo voo;
    private final ServicoHotel hotel;
    private final ServicoTransfer transfer;

    public AgenciaViagem(ServicoVoo voo, ServicoHotel hotel, ServicoTransfer transfer) {
        this.voo = voo;
        this.hotel = hotel;
        this.transfer = transfer;
    }

    public List<String> reservarPacoteCompleto(String cliente, String destino, int noites) {
        validar(noites);
        return List.of(
                voo.reservar(cliente, destino),
                hotel.reservar(cliente, destino, noites),
                transfer.agendar(cliente, destino));
    }

    public List<String> reservarPacoteEconomico(String cliente, String destino, int noites) {
        validar(noites);
        return List.of(
                voo.reservar(cliente, destino),
                hotel.reservar(cliente, destino, noites));
    }

    private void validar(int noites) {
        if (noites <= 0) {
            throw new IllegalArgumentException("A estadia deve ter ao menos uma noite");
        }
    }
}
