package pe.com.misterpet.dao;

import java.util.List;
import pe.com.misterpet.model.Categoria;

public interface CategoriaDAO {

          List<Categoria> findAll();

          List<Categoria> findAllCustom();

          Categoria findById(int codigo);

          boolean add(Categoria obj);

          boolean update(Categoria obj);

          boolean delete(Categoria obj);

          boolean enable(Categoria obj);

          boolean disable(Categoria obj);
}
