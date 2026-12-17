package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 * Exercici 18 · Esborrar una ressenya (remove)
 *
 * Tipus: Quantes sentències?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Escriu les sentències que s'envien.
 * 2. Es pot esborrar sense llegir-la abans?
 *
 * Aquest exercici modifica dades: executa ReiniciaDades abans de repetir-lo.
 */
public class Exercici18 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            Transaction tx = sessio.beginTransaction();
            Ressenya r = sessio.find(Ressenya.class, 3);
            Consola.marca("després del find");
            sessio.remove(r);
            Consola.marca("després del remove, abans del commit");
            tx.commit();
            Consola.mostra("esborrada: " + r);
        } finally {
            Orm.tanca();
        }
    }
}
