package br.unigran.infra.repository;

import br.unigran.domain.entity.Fornecedor;
import java.util.List;

public class FornecedorRepository implements br.unigran.domain.repository.FornecedorRepository {

    @Override
    public void salvar(Fornecedor fornecedor) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Fornecedor buscarPorId(Integer id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public List<Fornecedor> listar() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void atualizar(Fornecedor fornecedor) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void remover(Fornecedor fornecedor) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
