package br.ufjf.dcc.visitor;

import java.util.List;
import java.util.stream.Collectors;
public class Inventario {
    public List<String> avaliar(List<Ativo> ativos, AvaliadorAtivo avaliador) {
        return ativos.stream().map(ativo -> ativo.aceitar(avaliador)).collect(Collectors.toList());
    }
}
