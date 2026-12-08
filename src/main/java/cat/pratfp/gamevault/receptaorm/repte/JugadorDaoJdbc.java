package cat.pratfp.gamevault.receptaorm.repte;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** El punt de partida: el DAO dels jugadors amb JDBC. Ja funciona. */
public class JugadorDaoJdbc implements JugadorDao {

    private static final String COLUMNES =
            "id, nick, email, data_alta, ciutat";

    private final Connection con;

    public JugadorDaoJdbc(Connection con) {
        this.con = con;
    }

    @Override
    public List<Jugador> tots() {
        String sql = "SELECT " + COLUMNES + " FROM jugador ORDER BY id";
        List<Jugador> jugadors = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                jugadors.add(aJugador(rs));
            }
            return jugadors;
        } catch (SQLException e) {
            throw new DaoException("No s'han pogut llegir els jugadors", e);
        }
    }

    @Override
    public Optional<Jugador> perNick(String nick) {
        String sql = "SELECT " + COLUMNES + " FROM jugador WHERE nick = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nick);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(aJugador(rs))
                        : Optional.empty();
            }
        } catch (SQLException e) {
            throw new DaoException("No s'ha pogut llegir el jugador", e);
        }
    }

    @Override
    public void insereix(Jugador jugador) {
        String sql = "INSERT INTO jugador (nick, email, data_alta, ciutat) "
                + "VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql,
                Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, jugador.getNick());
            ps.setString(2, jugador.getEmail());
            ps.setObject(3, jugador.getDataAlta());
            ps.setString(4, jugador.getCiutat());
            ps.executeUpdate();
            try (ResultSet claus = ps.getGeneratedKeys()) {
                claus.next();
                jugador.setId(claus.getInt(1));
            }
        } catch (SQLException e) {
            throw new DaoException("No s'ha pogut desar el jugador", e);
        }
    }

    @Override
    public boolean esborra(int id) {
        String sql = "DELETE FROM jugador WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DaoException("No s'ha pogut esborrar el jugador", e);
        }
    }

    /** Fila del ResultSet -> objecte Jugador. */
    private Jugador aJugador(ResultSet rs) throws SQLException {
        Jugador jugador = new Jugador(
                rs.getString("nick"),
                rs.getString("email"),
                rs.getObject("data_alta", LocalDate.class),
                rs.getString("ciutat"));
        jugador.setId(rs.getInt("id"));
        return jugador;
    }
}
