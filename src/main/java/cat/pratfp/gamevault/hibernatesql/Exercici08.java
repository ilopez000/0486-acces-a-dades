package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;

/**
 * Exercici 8 · Comptar (COUNT)
 *
 * Tipus: Quin SQL genera?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Escriu l'SQL. Què compta exactament count(j)?
 * 2. Quin valor i de quin tipus Java retorna?
 */
public class Exercici08 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            Long rpg = sessio.createQuery(
                    "select count(j) from Joc j where j.genere = 'RPG'", Long.class)
                .getSingleResult();

            Consola.mostra(rpg);
        } finally {
            Orm.tanca();
        }
    }
}
