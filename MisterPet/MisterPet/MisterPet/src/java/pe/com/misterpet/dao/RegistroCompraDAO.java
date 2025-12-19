
package pe.com.misterpet.dao;

import java.util.List;
import pe.com.misterpet.model.DetalleRegistroCompra;
import pe.com.misterpet.model.RegistroCompra;

public interface RegistroCompraDAO {

          List<RegistroCompra> findAll();

          boolean add(RegistroCompra obj);

          boolean disable(RegistroCompra obj);

          boolean enable(RegistroCompra obj);

          int setNumber();

          boolean addDetails(DetalleRegistroCompra obj);
          boolean updateTotal(int nrocom, double total);
          
}
