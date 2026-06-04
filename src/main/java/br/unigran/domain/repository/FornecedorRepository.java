
package br.unigran.domain.repository;

import br.unigran.domain.entity.Fornecedor;
import java.util.List;


public interface FornecedorRepository {
       public void salvar(Fornecedor fornecedor);
       public Fornecedor buscarPorId(Integer id);
       public List<Fornecedor> listar();
       public void atualizar(Fornecedor fornecedor);
       public void remover(Fornecedor fornecedor);
}
