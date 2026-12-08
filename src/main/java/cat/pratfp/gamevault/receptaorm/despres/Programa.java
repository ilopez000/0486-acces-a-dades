package cat.pratfp.gamevault.receptaorm.despres;

import java.time.LocalDate;
import org.hibernate.Session;

/**
 * DESPRÉS: el programa fa servir el DAO amb Hibernate.
 * Compara'l amb abans.Programa: el cos és idèntic.
 */
public class Programa {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            JocDao dao = new JocDaoHibernate(sessio);

            System.out.println("1) Jocs: " + dao.tots().size());
            System.out.println("2) Joc 4: " + dao.perId(4).orElseThrow());
            System.out.println("   Joc 999 existeix? "
                    + dao.perId(999).isPresent());
            System.out.println("3) Jocs RPG: "
                    + dao.perGenere("RPG").size());

            Joc nou = new Joc("Prat Kart", "Curses",
                    LocalDate.of(2027, 3, 1), 3, 1);
            dao.insereix(nou);
            System.out.println("4) Alta: " + nou);

            nou.setTitol("Prat Kart Deluxe");
            nou.setPegi(7);
            dao.actualitza(nou);
            System.out.println("5) Canvi: "
                    + dao.perId(nou.getId()).orElseThrow());

            System.out.println("6) Esborrat? " + dao.esborra(nou.getId())
                    + " · Un altre cop? " + dao.esborra(nou.getId()));

            try {
                dao.insereix(new Joc("Joc fantasma", "RPG", null, 12, 999));
            } catch (DaoException e) {
                System.out.println("7) Error controlat: " + e.getMessage());
                System.out.println("   Causa: "
                        + e.getCause().getClass().getSimpleName());
            }
        } finally {
            Orm.tanca();
        }
    }
}
