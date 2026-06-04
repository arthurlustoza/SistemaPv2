package br.unigran.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemVendaDTO {
    private Integer id;
    private int quantidade;
    private double precoUnitario;
    private double subtotal;
    private Integer vendaId;
    private Integer produtoId;
}
