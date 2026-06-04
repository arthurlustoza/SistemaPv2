
package br.unigran.domain.repository;

import br.unigran.domain.entity.Venda;
import java.util.List;


public interface VendaRepository {
    public void salvar(Venda venda);
    public Venda buscarPorId(Integer id);
    public List<Venda> listar();
}
