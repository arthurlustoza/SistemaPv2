package br.unigran.infra.repository;

import br.unigran.domain.entity.Usuario;

public class UsuarioRepository implements br.unigran.domain.repository.UsuarioRepository {

    @Override
    public void salvar(Usuario usuario) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Usuario buscarPorId(Integer id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
