package br.unigran.domain.repository;

import br.unigran.domain.entity.Cliente;
import java.util.List;


public interface ClienteRepository {
    public void salvar(Cliente cliente);
    public void remover (Cliente cliente);
    public List<Cliente> listar (String where);
    public Cliente buscarPorId(Integer id);
    public void atualizar(Cliente cliente);
}
