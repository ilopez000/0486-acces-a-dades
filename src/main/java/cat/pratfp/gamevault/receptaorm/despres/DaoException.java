package cat.pratfp.gamevault.receptaorm.despres;

/** Error d'accés a dades: qui fa servir el DAO no veu Hibernate. */
public class DaoException extends RuntimeException {

    public DaoException(String missatge, Throwable causa) {
        super(missatge, causa);
    }
}
