package cat.pratfp.gamevault.hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;

/** Pas 2: guardar un objecte nou sense escriure cap INSERT. */
public class Pas2Crear {

    public static void main(String[] args) {
        Estudi nou = new Estudi("PratFP Studios", "Espanya", 2026);
        System.out.println("Abans de guardar, id = " + nou.getId());

        try (Session sessio = Orm.obreSessio()) {
            Transaction tx = sessio.beginTransaction();
            sessio.persist(nou);
            tx.commit();
        }

        System.out.println("Després de guardar, id = " + nou.getId());
        Orm.tanca();
    }
}
