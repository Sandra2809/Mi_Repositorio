package pe.com.misterpet.dao;

import java.util.List;
import pe.com.misterpet.model.Empleado;

public interface EmpleadoDAO {

          List<Empleado> findAll();

          List<Empleado> findAllCustom();

          Empleado findById(int codigo);

          boolean add(Empleado obj);

          boolean update(Empleado obj);

          boolean delete(Empleado obj);

          boolean enable(Empleado obj);

          boolean disable(Empleado obj);

          List<Empleado> login(Empleado obj);
}
