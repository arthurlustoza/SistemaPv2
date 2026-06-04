package br.unigran.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PagamentoDTO {
    private Integer id;
    private String tipo;
    private double valor;
    private Integer vendaId;
}
