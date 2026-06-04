
package br.unigran.domain.repository;

import br.unigran.domain.entity.Usuario;


public interface UsuarioRepository {
    public void salvar(Usuario usuario);
    public Usuario buscarPorId(Integer id);
}
