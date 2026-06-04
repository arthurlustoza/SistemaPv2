package br.unigran.infra.repository;

import br.unigran.domain.entity.EntradaProduto;

public class EntradaProdutoRepository implements br.unigran.domain.repository.EntradaProdutoRepository {

    @Override
    public void salvar(EntradaProduto entradaProduto) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public EntradaProduto buscarPorId(Integer id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
