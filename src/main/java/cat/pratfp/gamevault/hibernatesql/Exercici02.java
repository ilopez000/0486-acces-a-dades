package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;

import java.util.List;

/**
 * Exercici 2 · HQL amb un paràmetre i ordenació
 *
 * Tipus: Quin SQL genera?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Escriu l'SQL que s'envia.
 * 2. Quants jocs retorna i quin és el primer?
 */
public class Exercici02 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            List<Joc> jocs = sessio.createQuery(
                    "from Joc j where j.genere = :genere order by j.titol", Joc.class)
                .setParameter("genere", "RPG")
                .getResultList();

            Consola.mostra(jocs);
        } finally {
            Orm.tanca();
        }
    }
}
