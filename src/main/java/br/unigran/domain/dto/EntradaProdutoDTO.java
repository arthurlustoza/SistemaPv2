package br.unigran.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntradaProdutoDTO {
    private Integer id;
    private Date dataEntrada;
    private double valorTotal;
    private Integer fornecedorId;
    private Integer usuarioId;
    private List<ItemEntradaDTO> itens;
}
