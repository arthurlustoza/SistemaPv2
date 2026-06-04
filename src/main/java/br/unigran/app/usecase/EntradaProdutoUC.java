package br.unigran.app.usecase;

import br.unigran.domain.dto.*;
import br.unigran.domain.entity.*;
import br.unigran.domain.repository.*;

import java.util.Date;
import java.util.List;

public class EntradaProdutoUC {
    EntradaProdutoRepository entradaProdutoRepository;
    FornecedorRepository fornecedorRepository;
    UsuarioRepository usuarioRepository;
    ProdutoRepository produtoRepository;
    ItemEntradaRepository itemEntradaRepository;
    MovimentacaoEstoqueRepository movimentacaoEstoqueRepository;
    
    public EntradaProdutoUC(EntradaProdutoRepository entradaProdutoRepository, FornecedorRepository fornecedorRepository,
                           UsuarioRepository usuarioRepository, ProdutoRepository produtoRepository,
                           ItemEntradaRepository itemEntradaRepository, MovimentacaoEstoqueRepository movimentacaoEstoqueRepository) {
        this.entradaProdutoRepository = entradaProdutoRepository;
        this.fornecedorRepository = fornecedorRepository;
        this.usuarioRepository = usuarioRepository;
        this.produtoRepository = produtoRepository;
        this.itemEntradaRepository = itemEntradaRepository;
        this.movimentacaoEstoqueRepository = movimentacaoEstoqueRepository;
    }
    
    public void registrarEntrada(EntradaProdutoDTO entradaDTO) throws Exception {
        EntradaProduto entrada = new EntradaProduto();
        entrada.setDataEntrada(new Date());
        entrada.setValorTotal(entradaDTO.getValorTotal());
        
        if (entradaDTO.getFornecedorId() != null) {
            Fornecedor fornecedor = fornecedorRepository.buscarPorId(entradaDTO.getFornecedorId());
            entrada.setFornecedor(fornecedor);
        }
        
        if (entradaDTO.getUsuarioId() != null) {
            Usuario usuario = usuarioRepository.buscarPorId(entradaDTO.getUsuarioId());
            entrada.setUsuario(usuario);
        }
        
        entradaProdutoRepository.salvar(entrada);
        
        // Salvar itens da entrada
        if (entradaDTO.getItens() != null) {
            for (ItemEntradaDTO itemDTO : entradaDTO.getItens()) {
                ItemEntrada item = new ItemEntrada();
                item.setQuantidade(itemDTO.getQuantidade());
                item.setCustoUnitario(itemDTO.getCustoUnitario());
                item.setSubtotal(itemDTO.getSubtotal());
                item.setEntradaProduto(entrada);
                
                Produto produto = produtoRepository.buscarPorId(itemDTO.getProdutoId());
                
                // Criar movimentação de estoque (entrada)
                MovimentacaoEstoque movimentacao = new MovimentacaoEstoque();
                movimentacao.setDataMovimentacao(new Date());
                movimentacao.setTipo("ENTRADA");
                movimentacao.setQuantidade(itemDTO.getQuantidade());
                movimentacao.setProduto(produto);
                movimentacaoEstoqueRepository.salvar(movimentacao);
                
                // Atualizar estoque
                produto.setEstoqueAtual(produto.getEstoqueAtual() + itemDTO.getQuantidade());
                produtoRepository.atualizar(produto);
                
                item.setMovEstq(movimentacao);
                itemEntradaRepository.salvar(item);
            }
        }
    }
    
    public double calcularTotalEntrada(List<ItemEntradaDTO> itens) {
        double total = 0;
        for (ItemEntradaDTO item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }
    
    public EntradaProdutoDTO buscarPorId(Integer id) {
        EntradaProduto entrada = entradaProdutoRepository.buscarPorId(id);
        if (entrada == null) {
            return null;
        }
        return new EntradaProdutoDTO(
                entrada.getId(),
                entrada.getDataEntrada(),
                entrada.getValorTotal(),
                entrada.getFornecedor() != null ? entrada.getFornecedor().getId() : null,
                entrada.getUsuario() != null ? entrada.getUsuario().getId() : null,
                null
        );
    }
}
