package br.unigran.app.usecase;

import br.unigran.domain.dto.ProdutoDTO;
import br.unigran.domain.entity.Categoria;
import br.unigran.domain.entity.Produto;
import br.unigran.domain.repository.CategoriaRepository;
import br.unigran.domain.repository.ProdutoRepository;

public class ProdutoUC {
    ProdutoRepository produtoRepository;
    CategoriaRepository categoriaRepository;
    
    public ProdutoUC(ProdutoRepository produtoRepository, CategoriaRepository categoriaRepository) {
        this.produtoRepository = produtoRepository;
        this.categoriaRepository = categoriaRepository;
    }
    
    public void salvarProduto(ProdutoDTO produtoDTO) throws Exception {
        if(produtoDTO.getNome() == null || produtoDTO.getNome().isEmpty())
            throw new Exception("Nome Vazio !");
        if(produtoDTO.getPrecoVenda() <= 0)
            throw new Exception("Preço inválido !");
        
        Produto produto = new Produto();
        produto.setNome(produtoDTO.getNome());
        produto.setDescricao(produtoDTO.getDescricao());
        produto.setPrecoVenda(produtoDTO.getPrecoVenda());
        produto.setEstoqueAtual(produtoDTO.getEstoqueAtual());
        
        if (produtoDTO.getCategoriaId() != null) {
            Categoria categoria = categoriaRepository.buscarPorId(produtoDTO.getCategoriaId());
            produto.setCategoria(categoria);
        }
        
        produtoRepository.salvar(produto);
    }
    
    public ProdutoDTO buscarPorId(Integer id) {
        Produto produto = produtoRepository.buscarPorId(id);
        if (produto == null) {
            return null;
        }
        return new ProdutoDTO(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPrecoVenda(),
                produto.getEstoqueAtual(),
                produto.getCategoria() != null ? produto.getCategoria().getId() : null
        );
    }
    
    public void atualizarProduto(ProdutoDTO produtoDTO) throws Exception {
        if(produtoDTO.getNome() == null || produtoDTO.getNome().isEmpty())
            throw new Exception("Nome Vazio !");
        if(produtoDTO.getPrecoVenda() <= 0)
            throw new Exception("Preço inválido !");
        
        Produto produto = produtoRepository.buscarPorId(produtoDTO.getId());
        if (produto == null) {
            throw new Exception("Produto não encontrado");
        }
        produto.setNome(produtoDTO.getNome());
        produto.setDescricao(produtoDTO.getDescricao());
        produto.setPrecoVenda(produtoDTO.getPrecoVenda());
        produto.setEstoqueAtual(produtoDTO.getEstoqueAtual());
        
        if (produtoDTO.getCategoriaId() != null) {
            Categoria categoria = categoriaRepository.buscarPorId(produtoDTO.getCategoriaId());
            produto.setCategoria(categoria);
        }
        
        produtoRepository.atualizar(produto);
    }
    
    public void removerProduto(Integer id) throws Exception {
        Produto produto = produtoRepository.buscarPorId(id);
        if (produto == null) {
            throw new Exception("Produto não encontrado");
        }
        produtoRepository.remover(produto);
    }
    
    public boolean validarEstoque(Integer produtoId, int quantidade) {
        Produto produto = produtoRepository.buscarPorId(produtoId);
        if (produto == null) {
            return false;
        }
        return produto.getEstoqueAtual() >= quantidade;
    }
}
