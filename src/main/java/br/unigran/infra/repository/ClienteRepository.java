package br.unigran.infra.repository;

import br.unigran.domain.entity.Cliente;
import br.unigran.infra.persistence.JPAUtil;
import java.util.List;
import javax.persistence.EntityManager;

public class ClienteRepository implements br.unigran.domain.repository.ClienteRepository {

    private EntityManager getManager() {
        return JPAUtil.getJPAUtil().getEntityManager();
    }

    @Override
    public void salvar(Cliente cliente) {
        EntityManager em = getManager();
        try {
            em.getTransaction().begin();
            em.persist(cliente);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        }
    }

    @Override
    public void remover(Cliente cliente) {
        EntityManager em = getManager();
        try {
            em.getTransaction().begin();
            // Garante que o objeto está "attached" antes de remover
            Cliente attached = em.find(Cliente.class, cliente.getId());
            if (attached != null) em.remove(attached);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        }
    }

    @Override
    public List<Cliente> listar(String where) {
        String jpql = "SELECT c FROM Cliente c " + (where != null ? where : "");
        return getManager().createQuery(jpql, Cliente.class).getResultList();
    }

    @Override
    public Cliente buscarPorId(Integer id) {
        return getManager().find(Cliente.class, id);
    }

    @Override
    public void atualizar(Cliente cliente) {
        EntityManager em = getManager();
        try {
            em.getTransaction().begin();
            em.merge(cliente);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        }
    }
}
