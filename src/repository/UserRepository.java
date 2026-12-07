package repository;

import java.util.List;
import model.User;

public interface UserRepository extends CrudRepository<User, Integer> {
    List<User> search(String keyword);

    boolean emailDipakai(String email, int idUser);
}