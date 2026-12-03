package cat.pratfp.gamevault.hibernate;

import org.hibernate.Session;

import java.util.List;

/** Pas 1: llegir objectes de la base de dades sense escriure cap SELECT. */
public class Pas1Llegir {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {

            // a) Un sol estudi, buscat per la clau primària
            Estudi estudi = sessio.find(Estudi.class, 4);
            System.out.println("Estudi 4: " + estudi);

            // b) Tots els estudis (HQL: es pregunta per la classe, no per la taula)
            List<Estudi> tots = sessio
                    .createQuery("from Estudi order by nom", Estudi.class)
                    .getResultList();
            System.out.println("Tots els estudis:");
            for (Estudi e : tots) {
                System.out.println("  " + e);
            }

            // c) Amb una condició i un paràmetre
            List<Estudi> espanyols = sessio
                    .createQuery("from Estudi where pais = :pais", Estudi.class)
                    .setParameter("pais", "Espanya")
                    .getResultList();
            System.out.println("Estudis d'Espanya: " + espanyols.size());
        }
        Orm.tanca();
    }
}
