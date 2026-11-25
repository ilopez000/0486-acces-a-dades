package cat.pratfp.gamevault.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Pas 1: el problema. El programa principal fa de tot: obre la
 * connexió, escriu el SQL, llegeix les columnes i mostra el resultat.
 * Fixa't que el codi que llegeix un joc surt repetit dues vegades.
 */
public class Pas1SenseDao {

    public static void main(String[] args) throws SQLException {
        try (Connection con = Connexio.obre()) {

            // 1) Jocs de RPG
            String sql1 = "SELECT id, titol, genere, pegi FROM joc "
                    + "WHERE genere = ? ORDER BY id";
            try (PreparedStatement ps = con.prepareStatement(sql1)) {
                ps.setString(1, "RPG");
                try (ResultSet rs = ps.executeQuery()) {
                    System.out.println("Jocs de RPG:");
                    while (rs.next()) {
                        System.out.println("  " + rs.getInt("id") + " · "
                                + rs.getString("titol") + " (PEGI "
                                + rs.getInt("pegi") + ")");
                    }
                }
            }

            // 2) Fitxa d'un joc: el mateix codi de lectura, repetit
            String sql2 = "SELECT id, titol, genere, pegi FROM joc "
                    + "WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(sql2)) {
                ps.setInt(1, 4);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        System.out.println("Fitxa: " + rs.getInt("id")
                                + " · " + rs.getString("titol") + " ("
                                + rs.getString("genere") + ", PEGI "
                                + rs.getInt("pegi") + ")");
                    }
                }
            }
        }
    }
}
