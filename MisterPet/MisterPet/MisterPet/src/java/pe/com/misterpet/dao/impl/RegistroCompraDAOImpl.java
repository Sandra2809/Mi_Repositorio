package pe.com.misterpet.dao.impl;

import java.util.List;
import java.sql.*;
import java.util.ArrayList;
import pe.com.misterpet.bd.Conexion;
import pe.com.misterpet.dao.RegistroCompraDAO;
import pe.com.misterpet.model.Categoria;
import pe.com.misterpet.model.DetalleRegistroCompra;
import pe.com.misterpet.model.Empleado;
import pe.com.misterpet.model.Proveedor;
import pe.com.misterpet.model.RegistroCompra;


public class RegistroCompraDAOImpl implements RegistroCompraDAO {

    private final Conexion objconexion;
    private Connection xcon;
    private Statement st;
    private PreparedStatement pst;
    private CallableStatement cst;
    private ResultSet rs;


    public RegistroCompraDAOImpl() {
        this.objconexion = new Conexion();
    }


    @Override
    public List<RegistroCompra> findAll() {
        List<RegistroCompra> lista = new ArrayList<>();
        String sql = "{call sp_MostrarRegistroCompra()}";
       
        try {
            xcon = objconexion.obtenerConexion();
            cst = xcon.prepareCall(sql);
            rs = cst.executeQuery(); 
          

            while (rs.next()) {
                RegistroCompra obj = new RegistroCompra();
                Empleado objemp = new Empleado();
                Proveedor objprov = new Proveedor();
               
                obj.setNumero(rs.getInt("nrocom"));
                obj.setFecha(rs.getTimestamp("feccom").toLocalDateTime());
                obj.setEstado(rs.getBoolean("estcom"));
                obj.setTotal(rs.getDouble("totalcompra"));

                objemp.setNombre(rs.getString("nomemp"));
                objemp.setApellidopaterno(rs.getString("apepemp"));
                objemp.setApellidomaterno(rs.getString("apememp"));
                obj.setEmpleado(objemp);

                objprov.setNombre(rs.getString("nomprov"));
                objprov.setRepresentante(rs.getString("repprov"));
                obj.setProveedor(objprov);
                

                lista.add(obj);
            }
        } catch (SQLException ex) {
            System.out.println(ex.toString());
            
        } finally {
            objconexion.cerrarConexion(xcon);
        }
        return lista;
       
    }

    @Override
    public boolean add(RegistroCompra obj) {
        boolean resultado = false;
        String sql = "INSERT INTO registrocompra (feccom, estcom, codprov, codemp) VALUES (NOW(), ?, ?, ?)";
        

        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            

            pst.setBoolean(1, obj.isEstado());
            pst.setInt(2, obj.getProveedor().getCodigo());
            pst.setInt(3, obj.getEmpleado().getCodigo());
           
            int res = pst.executeUpdate();

            if (res == 1) {
                ResultSet rs = pst.getGeneratedKeys();
                if (rs.next()) {
                    obj.setNumero(rs.getInt(1)); // ← nrocom REAL
                }
                resultado = true;
            }

        } catch (SQLException ex) {
            System.out.println("Error add registrocompra: " + ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }
        return resultado;
    }

    // =========================================================
    // NUEVO MÉTODO: Actualizar el campo TOTAL en registrocompra
    // Nota: Asume que la tabla 'registrocompra' tiene una columna 'totalcom' 
    // o similar (Ej. 'totalcompra' como la usa el procedimiento almacenado).
    // Usaremos 'totalcompra' para consistencia con 'sp_MostrarRegistroCompra'.
    // =========================================================
    @Override
    public boolean updateTotal(int nrocom, double total) {
        boolean resultado = false;
        String sql = "UPDATE registrocompra SET totalcompra = ? WHERE nrocom = ?";
        
        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            
            pst.setDouble(1, total);
            pst.setInt(2, nrocom);

            int res = pst.executeUpdate();

            // --- LÍNEA DE DEPURACIÓN AGREGADA ---
            if (res == 1) {
                resultado = true;
                System.out.println("DEBUG: UPDATE TOTAL EXISTOSO. Compra: " + nrocom + ", Total: " + total);
            } else {
                System.out.println("DEBUG: FALLÓ UPDATE TOTAL. Compra: " + nrocom + ", Filas afectadas: " + res);
            }
            // ------------------------------------
            
        } catch (SQLException ex) {
            // Error si la columna 'totalcompra' no existe.
            System.out.println("Error updateTotal registrocompra: " + ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }
        return resultado;
    }


    @Override
public boolean disable(RegistroCompra obj) {
    boolean resultado = false;
    String sql = "UPDATE registrocompra SET estcom = 0 WHERE nrocom = ?";

    try {
        xcon = objconexion.obtenerConexion();
        pst = xcon.prepareStatement(sql);
        pst.setInt(1, obj.getNumero());

        resultado = pst.executeUpdate() > 0;

    } catch (SQLException ex) {
        System.out.println("Error disable registrocompra: " + ex.toString());
    } finally {
        objconexion.cerrarConexion(xcon);
    }

    return resultado;
}


    @Override
public boolean enable(RegistroCompra obj) {
    boolean resultado = false;
    String sql = "UPDATE registrocompra SET estcom = 1 WHERE nrocom = ?";

    try {
        xcon = objconexion.obtenerConexion();
        pst = xcon.prepareStatement(sql);
        pst.setInt(1, obj.getNumero());

        resultado = pst.executeUpdate() > 0;

    } catch (SQLException ex) {
        System.out.println("Error enable registrocompra: " + ex.toString());
    } finally {
        objconexion.cerrarConexion(xcon);
    }

    return resultado;
}


    @Override
    public int setNumber() {
        int siguiente = 1;
        String sql = "SELECT max(nrocom) as nrocom FROM registrocompra";
        try {
            xcon = objconexion.obtenerConexion();
            st = xcon.createStatement();
            rs = st.executeQuery(sql);
            if (rs.next() && rs.getObject(1) != null) {
                int ultimo = rs.getInt("nrocom");
                siguiente = ultimo + 1;
            }
        } catch (SQLException ex) {
            System.out.println(ex.toString());
        }
        return siguiente;
    }

    @Override
    public boolean addDetails(DetalleRegistroCompra obj) {
        boolean resultado = false;
        String sql = "insert into detalleregistrocompra(precom,cancom,nrocom,codpro) values(?,?,?,?)";
        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setDouble(1, obj.getPrecio());
            pst.setInt(2, obj.getCantidad());
            pst.setInt(3, obj.getRegistrocompra().getNumero());
            pst.setInt(4, obj.getProducto().getCodigo());
            int res = pst.executeUpdate();
            if (res == 1) {
                resultado = true;
            } else {
                resultado = false;
            }

        } catch (SQLException ex) {
            System.out.println(ex.toString());
        }
        return resultado;
    }

}