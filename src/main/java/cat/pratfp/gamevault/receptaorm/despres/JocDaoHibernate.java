package cat.pratfp.gamevault.receptaorm.despres;

import jakarta.persistence.PersistenceException;
import java.util.List;
import java.util.Optional;
import org.hibernate.Session;
import org.hibernate.Transaction;

/** DESPRÉS: el DAO amb Hibernate. Ni SQL ni mapatge fet a mà. */
public class JocDaoHibernate implements JocDao {

    private final Session sessio;

    public JocDaoHibernate(Session sessio) {
        this.sessio = sessio;
    }

    @Override
    public List<Joc> tots() {
        return sessio.createQuery("from Joc order by id", Joc.class)
                .getResultList();
    }

    @Override
    public Optional<Joc> perId(int id) {
        return Optional.ofNullable(sessio.find(Joc.class, id));
    }

    @Override
    public List<Joc> perGenere(String genere) {
        return sessio.createQuery(
                        "from Joc where genere = :genere order by id",
                        Joc.class)
                .setParameter("genere", genere)
                .getResultList();
    }

    @Override
    public void insereix(Joc joc) {
        Transaction tx = sessio.beginTransaction();
        try {
            sessio.persist(joc);
            tx.commit();
        } catch (PersistenceException e) {
            tx.rollback();
            throw new DaoException("No s'ha pogut desar el joc", e);
        }
    }

    @Override
    public void actualitza(Joc joc) {
        Transaction tx = sessio.beginTransaction();
        try {
            sessio.merge(joc);
            tx.commit();
        } catch (PersistenceException e) {
            tx.rollback();
            throw new DaoException("No s'ha pogut actualitzar el joc", e);
        }
    }

    @Override
    public boolean esborra(int id) {
        Joc joc = sessio.find(Joc.class, id);
        if (joc == null) {
            return false;
        }
        Transaction tx = sessio.beginTransaction();
        try {
            sessio.remove(joc);
            tx.commit();
            return true;
        } catch (PersistenceException e) {
            tx.rollback();
            throw new DaoException("No s'ha pogut esborrar el joc", e);
        }
    }
}
