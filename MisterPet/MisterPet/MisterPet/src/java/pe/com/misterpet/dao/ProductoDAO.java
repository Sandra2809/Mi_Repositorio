package pe.com.misterpet.dao;

import java.util.List;
import pe.com.misterpet.model.Producto;

public interface ProductoDAO {
    List<Producto> findAll();
    List<Producto> findAllCustom();
    Producto findById(int codigo);
    boolean add(Producto obj);
    boolean update(Producto obj);
    boolean delete(Producto obj);
    boolean enable(Producto obj);
    boolean disable(Producto obj);
}
