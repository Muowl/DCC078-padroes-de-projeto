package padroes.composite;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PedidoTest {

    private static final double DELTA = 0.001;

    @Test
    void deveCalcularTotalDeProdutosIndividuais() {
        Pedido pedido = new Pedido();
        pedido.adicionar(new Produto("Mouse", 80.0));
        pedido.adicionar(new Produto("Teclado", 120.0));

        assertEquals(200.0, pedido.calcularTotal(), DELTA);
        assertEquals(2, pedido.contarProdutos());
    }

    @Test
    void deveAplicarDescontoDoKit() {
        Kit kit = new Kit("Kit Escritório", 0.10);
        kit.adicionar(new Produto("Mouse", 80.0));
        kit.adicionar(new Produto("Teclado", 120.0));

        assertEquals(180.0, kit.getPreco(), DELTA);
        assertEquals(2, kit.contarProdutos());
    }

    @Test
    void deveTratarKitDentroDeKit() {
        Kit perifericos = new Kit("Periféricos", 0.10);
        perifericos.adicionar(new Produto("Mouse", 80.0));
        perifericos.adicionar(new Produto("Teclado", 120.0));

        Kit estacao = new Kit("Estação de Trabalho", 0.5);
        estacao.adicionar(perifericos);
        estacao.adicionar(new Produto("Monitor", 820.0));

        assertEquals(500.0, estacao.getPreco(), DELTA);
        assertEquals(3, estacao.contarProdutos());
    }

    @Test
    void deveSomarProdutosEKitsNoMesmoPedido() {
        Kit kit = new Kit("Kit Escritório", 0.10);
        kit.adicionar(new Produto("Mouse", 80.0));
        kit.adicionar(new Produto("Teclado", 120.0));

        Pedido pedido = new Pedido();
        pedido.adicionar(kit);
        pedido.adicionar(new Produto("Webcam", 150.0));

        assertEquals(330.0, pedido.calcularTotal(), DELTA);
        assertEquals(3, pedido.contarProdutos());
    }

    @Test
    void deveAtualizarPrecoAoRemoverItemDoKit() {
        Produto mouse = new Produto("Mouse", 80.0);
        Kit kit = new Kit("Kit", 0.0);
        kit.adicionar(mouse);
        kit.adicionar(new Produto("Teclado", 120.0));
        kit.remover(mouse);

        assertEquals(120.0, kit.getPreco(), DELTA);
        assertEquals(1, kit.contarProdutos());
    }

    @Test
    void deveRetornarZeroParaPedidoEKitVazios() {
        assertEquals(0.0, new Pedido().calcularTotal(), DELTA);
        assertEquals(0.0, new Kit("Vazio", 0.2).getPreco(), DELTA);
    }

    @Test
    void deveRejeitarValoresInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new Produto("Mouse", -1));
        assertThrows(IllegalArgumentException.class, () -> new Kit("Kit", 1.5));
    }
}
