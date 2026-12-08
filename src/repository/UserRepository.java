
package repository;

import java.util.List;
import model.User;

public interface UserRepository extends ReadRepository<User, Integer>,
                                        WriteRepository<User, Integer> {

    @Override
    List<User> findAll();

    @Override
    User findById(Integer idUser);

    @Override
    boolean save(User user);

    @Override
    boolean update(User user);

    @Override
    boolean delete(Integer idUser);

    List<User> search(String keyword);

    boolean emailDipakai(String email, int idUser);
}
