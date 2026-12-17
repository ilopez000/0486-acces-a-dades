package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 * Exercici 17 · Desar un objecte desconnectat (merge)
 *
 * Tipus: Quantes sentències?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Quines sentències envia s2? Per què n'hi ha més d'una?
 * 2. Què passaria si en lloc de merge cridéssim persist(j)?
 *
 * Aquest exercici modifica dades: executa ReiniciaDades abans de repetir-lo.
 */
public class Exercici17 {

    public static void main(String[] args) {
        try {
            Jugador j;
            try (Session s1 = Orm.obreSessio()) {
                j = s1.find(Jugador.class, 12);
            }   // s1 tancada: j queda desconnectat
            Consola.marca("s1 tancada");
            j.setCiutat("Barcelona");

            try (Session s2 = Orm.obreSessio()) {
                Transaction tx = s2.beginTransaction();
                s2.merge(j);
                Consola.marca("després del merge, abans del commit");
                tx.commit();
            }
        } finally {
            Orm.tanca();
        }
    }
}
