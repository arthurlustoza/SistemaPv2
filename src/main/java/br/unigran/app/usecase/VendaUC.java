package br.unigran.app.usecase;

import br.unigran.domain.dto.*;
import br.unigran.domain.entity.*;
import br.unigran.domain.repository.*;

import java.util.Date;
import java.util.List;

public class VendaUC {
    VendaRepository vendaRepository;
    ClienteRepository clienteRepository;
    UsuarioRepository usuarioRepository;
    ProdutoRepository produtoRepository;
    ItemVendaRepository itemVendaRepository;
    PagamentoRepository pagamentoRepository;
    MovimentacaoEstoqueRepository movimentacaoEstoqueRepository;
    
    public VendaUC(VendaRepository vendaRepository, ClienteRepository clienteRepository,
                   UsuarioRepository usuarioRepository, ProdutoRepository produtoRepository,
                   ItemVendaRepository itemVendaRepository, PagamentoRepository pagamentoRepository,
                   MovimentacaoEstoqueRepository movimentacaoEstoqueRepository) {
        this.vendaRepository = vendaRepository;
        this.clienteRepository = clienteRepository;
        this.usuarioRepository = usuarioRepository;
        this.produtoRepository = produtoRepository;
        this.itemVendaRepository = itemVendaRepository;
        this.pagamentoRepository = pagamentoRepository;
        this.movimentacaoEstoqueRepository = movimentacaoEstoqueRepository;
    }
    
    public void realizarVenda(VendaDTO vendaDTO) throws Exception {
        Venda venda = new Venda();
        venda.setDataVenda(new Date());
        venda.setValorTotal(vendaDTO.getValorTotal());
        
        if (vendaDTO.getClienteId() != null) {
            Cliente cliente = clienteRepository.buscarPorId(vendaDTO.getClienteId());
            venda.setCliente(cliente);
        }
        
        if (vendaDTO.getUsuarioId() != null) {
            Usuario usuario = usuarioRepository.buscarPorId(vendaDTO.getUsuarioId());
            venda.setUsuario(usuario);
        }
        
        vendaRepository.salvar(venda);
        
        // Salvar itens da venda
        if (vendaDTO.getItens() != null) {
            for (ItemVendaDTO itemDTO : vendaDTO.getItens()) {
                // Validar estoque
                if (!validarEstoque(itemDTO.getProdutoId(), itemDTO.getQuantidade())) {
                    throw new Exception("Produto sem estoque disponível");
                }
                
                ItemVenda item = new ItemVenda();
                item.setQuantidade(itemDTO.getQuantidade());
                item.setPrecoUnitario(itemDTO.getPrecoUnitario());
                item.setSubtotal(itemDTO.getSubtotal());
                item.setVenda(venda);
                
                Produto produto = produtoRepository.buscarPorId(itemDTO.getProdutoId());
                
                // Criar movimentação de estoque (saída)
                MovimentacaoEstoque movimentacao = new MovimentacaoEstoque();
                movimentacao.setDataMovimentacao(new Date());
                movimentacao.setTipo("SAIDA");
                movimentacao.setQuantidade(itemDTO.getQuantidade());
                movimentacao.setProduto(produto);
                movimentacaoEstoqueRepository.salvar(movimentacao);
                
                // Atualizar estoque
                produto.setEstoqueAtual(produto.getEstoqueAtual() - itemDTO.getQuantidade());
                produtoRepository.atualizar(produto);
                
                item.setMovEstq(movimentacao);
                itemVendaRepository.salvar(item);
            }
        }
        
        // Salvar pagamentos
        if (vendaDTO.getPagamentos() != null) {
            for (PagamentoDTO pagDTO : vendaDTO.getPagamentos()) {
                Pagamento pagamento = new Pagamento();
                pagamento.setTipo(pagDTO.getTipo());
                pagamento.setValor(pagDTO.getValor());
                pagamento.setVenda(venda);
                pagamentoRepository.salvar(pagamento);
            }
        }
    }
    
    public boolean validarEstoque(Integer produtoId, int quantidade) {
        Produto produto = produtoRepository.buscarPorId(produtoId);
        if (produto == null) {
            return false;
        }
        return produto.getEstoqueAtual() >= quantidade;
    }
    
    public double calcularTotal(List<ItemVendaDTO> itens) {
        double total = 0;
        for (ItemVendaDTO item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }
    
    public VendaDTO buscarPorId(Integer id) {
        Venda venda = vendaRepository.buscarPorId(id);
        if (venda == null) {
            return null;
        }
        return new VendaDTO(
                venda.getId(),
                venda.getDataVenda(),
                venda.getValorTotal(),
                venda.getUsuario() != null ? venda.getUsuario().getId() : null,
                venda.getCliente() != null ? venda.getCliente().getId() : null,
                null,
                null
        );
    }
}
