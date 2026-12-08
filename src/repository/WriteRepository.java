
package repository;

import java.sql.SQLException;

public interface WriteRepository<T, ID> {
    boolean save(T data) throws SQLException;
    boolean update(T data) throws SQLException;
    boolean delete(ID id) throws SQLException;
}
