package cat.pratfp.gamevault.receptaorm.repte;

/** Error d'accés a dades: qui fa servir el DAO no veu ni JDBC ni Hibernate. */
public class DaoException extends RuntimeException {

    public DaoException(String missatge, Throwable causa) {
        super(missatge, causa);
    }
}
