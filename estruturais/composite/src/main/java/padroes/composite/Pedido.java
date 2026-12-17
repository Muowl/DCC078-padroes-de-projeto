package padroes.composite;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private final List<ItemCatalogo> itens = new ArrayList<>();

    public void adicionar(ItemCatalogo item) {
        itens.add(item);
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemCatalogo item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    public int contarProdutos() {
        int total = 0;
        for (ItemCatalogo item : itens) {
            total += item.contarProdutos();
        }
        return total;
    }
}
