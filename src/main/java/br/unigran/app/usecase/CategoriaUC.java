
package br.unigran.app.usecase;

import br.unigran.domain.dto.CategoriaDTO;
import br.unigran.domain.entity.Categoria;
import br.unigran.domain.repository.CategoriaRepository;


public class CategoriaUC {
    CategoriaRepository repository;
    
    public CategoriaUC(CategoriaRepository repository) {
        this.repository = repository;
    }
    
    public void salvarCategoria(CategoriaDTO categoriaDTO) throws Exception {
        if(categoriaDTO.getNome() == null || categoriaDTO.getNome().isEmpty())
            throw new Exception("Nome Vazio !");
        
        Categoria categoria = new Categoria();
        categoria.setNome(categoriaDTO.getNome());
        repository.salvar(categoria);
    }
    
    public CategoriaDTO buscarPorId(Integer id) {
        Categoria categoria = repository.buscarPorId(id);
        if (categoria == null) {
            return null;
        }
        return new CategoriaDTO(categoria.getId(), categoria.getNome());
    }
    
    public void atualizarCategoria(CategoriaDTO categoriaDTO) throws Exception {
        if(categoriaDTO.getNome() == null || categoriaDTO.getNome().isEmpty())
            throw new Exception("Nome Vazio !");
        
        Categoria categoria = repository.buscarPorId(categoriaDTO.getId());
        if (categoria == null) {
            throw new Exception("Categoria não encontrada");
        }
        categoria.setNome(categoriaDTO.getNome());
        repository.atualizar(categoria);
    }
    
    public void removerCategoria(Integer id) throws Exception {
        Categoria categoria = repository.buscarPorId(id);
        if (categoria == null) {
            throw new Exception("Categoria não encontrada");
        }
        repository.remover(categoria);
    }
}
