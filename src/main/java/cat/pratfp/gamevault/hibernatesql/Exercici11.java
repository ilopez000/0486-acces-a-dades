package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;

import java.util.List;

/**
 * Exercici 11 · Navegar per una relació (join implícit)
 *
 * Tipus: Quin SQL genera?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Escriu l'SQL. Quina taula s'hi afegeix i amb quina condició?
 * 2. Quins jocs surten?
 */
public class Exercici11 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            List<Joc> jocs = sessio.createQuery(
                    "from Joc j where j.estudi.pais = :pais order by j.titol", Joc.class)
                .setParameter("pais", "Espanya")
                .getResultList();

            Consola.mostra(jocs);
        } finally {
            Orm.tanca();
        }
    }
}
