package cat.pratfp.gamevault.receptaorm.abans;

/** Error d'accés a dades: qui fa servir el DAO no veu JDBC. */
public class DaoException extends RuntimeException {

    public DaoException(String missatge, Throwable causa) {
        super(missatge, causa);
    }
}
