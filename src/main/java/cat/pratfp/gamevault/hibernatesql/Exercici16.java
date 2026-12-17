package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;

/**
 * Exercici 16 · Modificar un objecte (dirty checking)
 *
 * Tipus: Quantes sentències?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Quines sentències s'envien i en quin moment?
 * 2. Quines columnes surten al SET?
 *
 * Aquest exercici modifica dades: executa ReiniciaDades abans de repetir-lo.
 */
public class Exercici16 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            Transaction tx = sessio.beginTransaction();
            Joc gta6 = sessio.find(Joc.class, 23);
            Consola.marca("després del find");
            gta6.setDataLlancament(LocalDate.of(2026, 11, 19));
            Consola.marca("després del set, abans del commit");
            tx.commit();
            Consola.mostra(gta6);
        } finally {
            Orm.tanca();
        }
    }
}
