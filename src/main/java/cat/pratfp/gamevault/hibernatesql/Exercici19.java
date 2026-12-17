package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 * Exercici 19 · Actualització massiva amb HQL
 *
 * Tipus: Quin SQL genera?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Escriu l'SQL. Quantes files canvia?
 * 2. En què és diferent de l'exercici 16?
 *
 * Aquest exercici modifica dades: executa ReiniciaDades abans de repetir-lo.
 */
public class Exercici19 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            Transaction tx = sessio.beginTransaction();
            int files = sessio.createMutationQuery(
                    "update Joc j set j.pegi = :pegi where j.pegi is null")
                .setParameter("pegi", 18)
                .executeUpdate();
            Consola.marca("després de l'executeUpdate, abans del commit");
            tx.commit();
            Consola.mostra("files modificades: " + files);
        } finally {
            Orm.tanca();
        }
    }
}
