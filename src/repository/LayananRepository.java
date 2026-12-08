package repository;

import java.sql.SQLException;
import java.util.List;
import model.Layanan;

public interface LayananRepository extends ReadRepository<Layanan, Integer>, 
                                           WriteRepository<Layanan, Integer>{
    List<Layanan> findAll() throws SQLException;
    List<Layanan> search(String keyword) throws SQLException;
    boolean save(Layanan layanan) throws SQLException;
    boolean update(Layanan layanan) throws SQLException;
    boolean delete(Integer idLayanan) throws SQLException;
}