package cat.pratfp.gamevault.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** El COM: la implementació del JocDao amb JDBC i MariaDB. */
public class JocDaoJdbc implements JocDao {

    private static final String COLUMNES =
            "id, titol, genere, data_llancament, pegi, estudi_id";

    private final Connection con;

    /** El DAO rep la connexió: qui l'obre és qui la tanca. */
    public JocDaoJdbc(Connection con) {
        this.con = con;
    }

    @Override
    public List<Joc> tots() {
        String sql = "SELECT " + COLUMNES + " FROM joc ORDER BY id";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            return llegeixLlista(ps);
        } catch (SQLException e) {
            throw new DaoException("No s'han pogut llegir els jocs", e);
        }
    }

    @Override
    public Optional<Joc> perId(int id) {
        String sql = "SELECT " + COLUMNES + " FROM joc WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(aJoc(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new DaoException("No s'ha pogut llegir el joc " + id, e);
        }
    }

    @Override
    public List<Joc> perGenere(String genere) {
        String sql = "SELECT " + COLUMNES + " FROM joc "
                + "WHERE genere = ? ORDER BY id";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, genere);
            return llegeixLlista(ps);
        } catch (SQLException e) {
            throw new DaoException("No s'han pogut llegir els jocs de "
                    + genere, e);
        }
    }

    @Override
    public int compta() {
        String sql = "SELECT COUNT(*) FROM joc";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        } catch (SQLException e) {
            throw new DaoException("No s'han pogut comptar els jocs", e);
        }
    }

    @Override
    public Joc insereix(Joc joc) {
        String sql = "INSERT INTO joc (titol, genere, data_llancament, "
                + "pegi, estudi_id) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql,
                Statement.RETURN_GENERATED_KEYS)) {
            omple(ps, joc);
            ps.executeUpdate();
            try (ResultSet claus = ps.getGeneratedKeys()) {
                claus.next();
                return joc.ambId(claus.getInt(1));
            }
        } catch (SQLException e) {
            throw new DaoException("No s'ha pogut desar el joc "
                    + joc.titol(), e);
        }
    }

    @Override
    public boolean actualitza(Joc joc) {
        String sql = "UPDATE joc SET titol = ?, genere = ?, "
                + "data_llancament = ?, pegi = ?, estudi_id = ? "
                + "WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            omple(ps, joc);
            ps.setInt(6, joc.id());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DaoException("No s'ha pogut actualitzar el joc "
                    + joc.id(), e);
        }
    }

    @Override
    public boolean esborra(int id) {
        String sql = "DELETE FROM joc WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DaoException("No s'ha pogut esborrar el joc " + id,
                    e);
        }
    }

    // ---- Mètodes privats: el codi que abans es repetia ----

    /** Converteix la fila actual del ResultSet en un Joc. */
    private Joc aJoc(ResultSet rs) throws SQLException {
        return new Joc(
                rs.getInt("id"),
                rs.getString("titol"),
                rs.getString("genere"),
                rs.getObject("data_llancament", LocalDate.class),
                rs.getObject("pegi", Integer.class),
                rs.getInt("estudi_id"));
    }

    /** Executa la consulta i passa totes les files a una llista. */
    private List<Joc> llegeixLlista(PreparedStatement ps)
            throws SQLException {
        List<Joc> jocs = new ArrayList<>();
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                jocs.add(aJoc(rs));
            }
        }
        return jocs;
    }

    /** Omple els cinc primers paràmetres amb les dades del joc. */
    private void omple(PreparedStatement ps, Joc joc) throws SQLException {
        ps.setString(1, joc.titol());
        ps.setString(2, joc.genere());
        ps.setObject(3, joc.dataLlancament(), Types.DATE);
        ps.setObject(4, joc.pegi(), Types.TINYINT);
        ps.setInt(5, joc.estudiId());
    }
}
