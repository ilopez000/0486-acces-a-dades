package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;

import java.util.List;

/**
 * Exercici 6 · Una llista de valors (IN)
 *
 * Tipus: Quin SQL genera?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Escriu l'SQL. Quants ? hi ha?
 * 2. Quants jocs retorna?
 */
public class Exercici06 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            List<Joc> jocs = sessio.createQuery(
                    "from Joc j where j.genere in :generes order by j.genere, j.titol", Joc.class)
                .setParameter("generes", List.of("Plataformes", "Roguelike"))
                .getResultList();

            Consola.mostra(jocs);
        } finally {
            Orm.tanca();
        }
    }
}
