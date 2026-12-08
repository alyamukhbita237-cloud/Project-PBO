package repository;

import java.sql.SQLException;
import java.util.List;

public interface ReadRepository<T, ID> {
    List<T> findAll()throws SQLException;
    T findById(ID id)throws SQLException;
}
