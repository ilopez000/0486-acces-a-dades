package cat.pratfp.gamevault.dao;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Pas 5 (repte): quan EstudiDaoJdbc estigui fet, aquest programa ha
 * de mostrar els estudis, els del Japó i l'estudi 2. L'alta queda
 * dins d'una transacció que es desfà, així les dades no canvien.
 */
public class Pas5RepteEstudis {

    public static void main(String[] args) throws SQLException {
        try (Connection con = Connexio.obre()) {
            EstudiDao dao = new EstudiDaoJdbc(con);

            System.out.println("Estudis: " + dao.tots().size());
            System.out.println("Del Japó:");
            dao.perPais("Japó").forEach(e ->
                    System.out.println("  " + e.nom() + " ("
                            + e.anyFundacio() + ")"));
            System.out.println("Estudi 2: "
                    + dao.perId(2).map(Estudi::nom).orElse("cap"));

            con.setAutoCommit(false);
            Estudi nou = dao.insereix(
                    new Estudi(null, "Prat Studios", "Espanya", 2026));
            System.out.println("Alta: id " + nou.id() + " · " + nou.nom());
            con.rollback();
            System.out.println("Desfeta. Estudis: " + dao.tots().size());
        }
    }
}
