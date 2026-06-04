package br.unigran.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovimentacaoEstoqueDTO {
    private Integer id;
    private Date dataMovimentacao;
    private String tipo;
    private int quantidade;
    private Integer produtoId;
}
