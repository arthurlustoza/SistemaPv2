package br.unigran.infra.repository;

import br.unigran.domain.entity.Produto;
import java.util.List;

public class ProdutoRepository implements br.unigran.domain.repository.ProdutoRepository {

    @Override
    public void salvar(Produto produto) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Produto buscarPorId(Integer id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public List<Produto> listar() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void atualizar(Produto produto) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void remover(Produto produto) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
