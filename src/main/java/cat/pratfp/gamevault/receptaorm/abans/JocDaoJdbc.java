package cat.pratfp.gamevault.receptaorm.abans;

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

/** ABANS: el DAO amb JDBC. Tot el SQL i tot el mapatge es fan a mà. */
public class JocDaoJdbc implements JocDao {

    private static final String COLUMNES =
            "id, titol, genere, data_llancament, pegi, estudi_id";

    private final Connection con;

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
            throw new DaoException("No s'han pogut llegir els jocs", e);
        }
    }

    @Override
    public void insereix(Joc joc) {
        String sql = "INSERT INTO joc (titol, genere, data_llancament, "
                + "pegi, estudi_id) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql,
                Statement.RETURN_GENERATED_KEYS)) {
            omple(ps, joc);
            ps.executeUpdate();
            try (ResultSet claus = ps.getGeneratedKeys()) {
                claus.next();
                joc.setId(claus.getInt(1));
            }
        } catch (SQLException e) {
            throw new DaoException("No s'ha pogut desar el joc", e);
        }
    }

    @Override
    public void actualitza(Joc joc) {
        String sql = "UPDATE joc SET titol = ?, genere = ?, "
                + "data_llancament = ?, pegi = ?, estudi_id = ? "
                + "WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            omple(ps, joc);
            ps.setInt(6, joc.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException("No s'ha pogut actualitzar el joc", e);
        }
    }

    @Override
    public boolean esborra(int id) {
        String sql = "DELETE FROM joc WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DaoException("No s'ha pogut esborrar el joc", e);
        }
    }

    // ---- El mapatge fet a mà: fila <-> objecte ----

    /** Fila del ResultSet -> objecte Joc. */
    private Joc aJoc(ResultSet rs) throws SQLException {
        Joc joc = new Joc(
                rs.getString("titol"),
                rs.getString("genere"),
                rs.getObject("data_llancament", LocalDate.class),
                rs.getObject("pegi", Integer.class),
                rs.getInt("estudi_id"));
        joc.setId(rs.getInt("id"));
        return joc;
    }

    /** Totes les files del resultat -> llista de jocs. */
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

    /** Objecte Joc -> els cinc primers paràmetres del SQL. */
    private void omple(PreparedStatement ps, Joc joc) throws SQLException {
        ps.setString(1, joc.getTitol());
        ps.setString(2, joc.getGenere());
        ps.setObject(3, joc.getDataLlancament(), Types.DATE);
        ps.setObject(4, joc.getPegi(), Types.TINYINT);
        ps.setInt(5, joc.getEstudiId());
    }
}
