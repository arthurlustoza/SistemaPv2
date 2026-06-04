package br.unigran.infra.repository;

import br.unigran.domain.entity.Venda;
import java.util.List;

public class VendaRepository implements br.unigran.domain.repository.VendaRepository {

    @Override
    public void salvar(Venda venda) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Venda buscarPorId(Integer id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public List<Venda> listar() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
