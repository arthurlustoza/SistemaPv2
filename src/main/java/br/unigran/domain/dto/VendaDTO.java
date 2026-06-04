package br.unigran.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VendaDTO {
    private Integer id;
    private Date dataVenda;
    private double valorTotal;
    private Integer usuarioId;
    private Integer clienteId;
    private List<ItemVendaDTO> itens;
    private List<PagamentoDTO> pagamentos;
}
