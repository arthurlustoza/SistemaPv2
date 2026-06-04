package br.unigran.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemEntradaDTO {
    private Integer id;
    private int quantidade;
    private double custoUnitario;
    private double subtotal;
    private Integer entradaProdutoId;
    private Integer produtoId;
}
