package cat.pratfp.gamevault.hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;

/** Pas 3: modificar i esborrar sense escriure cap UPDATE ni cap DELETE. */
public class Pas3ModificarIEsborrar {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {

            Estudi estudi = sessio
                    .createQuery("from Estudi where nom = :nom", Estudi.class)
                    .setParameter("nom", "PratFP Studios")
                    .getSingleResultOrNull();

            if (estudi == null) {
                System.out.println("No hi ha cap PratFP Studios: executa primer Pas2Crear.");
                return;
            }

            // a) Modificar: només canviem l'objecte
            Transaction tx = sessio.beginTransaction();
            estudi.setPais("Catalunya");
            tx.commit();
            System.out.println("Modificat: " + estudi);

            // b) Esborrar
            tx = sessio.beginTransaction();
            sessio.remove(estudi);
            tx.commit();
            System.out.println("Esborrat. Existeix encara? "
                    + (sessio.find(Estudi.class, estudi.getId()) != null));
        } finally {
            Orm.tanca();
        }
    }
}
