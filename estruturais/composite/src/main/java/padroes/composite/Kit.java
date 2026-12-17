package padroes.composite;

import java.util.ArrayList;
import java.util.List;

public class Kit implements ItemCatalogo {

    private final String nome;
    private final double desconto;
    private final List<ItemCatalogo> itens = new ArrayList<>();

    public Kit(String nome, double desconto) {
        if (desconto < 0 || desconto > 1) {
            throw new IllegalArgumentException("Desconto deve estar entre 0 e 1");
        }
        this.nome = nome;
        this.desconto = desconto;
    }

    public void adicionar(ItemCatalogo item) {
        itens.add(item);
    }

    public void remover(ItemCatalogo item) {
        itens.remove(item);
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public double getPreco() {
        double soma = 0;
        for (ItemCatalogo item : itens) {
            soma += item.getPreco();
        }
        return soma * (1 - desconto);
    }

    @Override
    public int contarProdutos() {
        int total = 0;
        for (ItemCatalogo item : itens) {
            total += item.contarProdutos();
        }
        return total;
    }
}
