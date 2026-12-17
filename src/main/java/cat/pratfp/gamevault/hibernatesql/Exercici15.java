package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;

/**
 * Exercici 15 · Inserir un jugador (persist)
 *
 * Tipus: Quin SQL genera?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Escriu l'SQL. Hi apareix la columna id?
 * 2. Què escriu la línia (1)? Per què ja té valor si encara no s'ha fet el commit?
 *
 * Aquest exercici modifica dades: executa ReiniciaDades abans de repetir-lo.
 */
public class Exercici15 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            Transaction tx = sessio.beginTransaction();
            Jugador nou = new Jugador("pratgamer", "prat.gamer@example.com",
                    LocalDate.of(2026, 12, 10), "El Prat de Llobregat");
            sessio.persist(nou);
            Consola.mostra(nou.getId());   // (1)
            Consola.marca("ara ve el commit");
            tx.commit();
        } finally {
            Orm.tanca();
        }
    }
}
