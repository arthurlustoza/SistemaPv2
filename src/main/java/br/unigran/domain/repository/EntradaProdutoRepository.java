
package br.unigran.domain.repository;

import br.unigran.domain.entity.EntradaProduto;


public interface EntradaProdutoRepository {
    public void salvar(EntradaProduto entradaProduto);
    public EntradaProduto buscarPorId(Integer id);
}
