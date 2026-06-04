
package br.unigran.domain.repository;

import br.unigran.domain.entity.Categoria;
import java.util.List;


public interface CategoriaRepository {
    public void salvar(Categoria categoria);
    public Categoria buscarPorId(Integer id);
    public List<Categoria> listar();
    public void atualizar(Categoria categoria);
    public void remover(Categoria categoria);
}
