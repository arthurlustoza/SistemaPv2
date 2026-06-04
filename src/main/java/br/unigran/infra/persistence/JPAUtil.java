
package br.unigran.infra.persistence;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAUtil {

    private EntityManagerFactory emf;
    private EntityManager em;
    private static JPAUtil jpa = new JPAUtil();

    private JPAUtil() {
        emf = Persistence.createEntityManagerFactory("br.unigran_SistemaPv2_jar_1.0-SNAPSHOTPU");
        em = emf.createEntityManager();
    }

    public static JPAUtil getJPAUtil() {
        return jpa;
    }

    public EntityManager getEntityManager() {
        return em;
    }

}
