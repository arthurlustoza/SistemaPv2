
package br.unigran.domain.repository;

import br.unigran.domain.entity.Produto;
import java.util.List;


public interface ProdutoRepository {
    public void salvar(Produto produto);
    public Produto buscarPorId(Integer id);
    public List<Produto> listar();
    public void atualizar(Produto produto);
    public void remover(Produto produto);
}
