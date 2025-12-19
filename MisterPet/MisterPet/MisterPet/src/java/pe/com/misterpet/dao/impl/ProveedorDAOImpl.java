
package pe.com.misterpet.dao.impl;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import pe.com.misterpet.bd.Conexion;
import pe.com.misterpet.dao.ProveedorDAO;
import pe.com.misterpet.model.Distrito;
import pe.com.misterpet.model.Proveedor;


/**
 *
 * @author PC
 */
public class ProveedorDAOImpl implements ProveedorDAO {

    private final Conexion objconexion;
    private Connection xcon;
    private Statement st;
    private PreparedStatement pst;
    private ResultSet rs;

    public ProveedorDAOImpl() {
        this.objconexion = new Conexion();
    }

    @Override
    public List<Proveedor> findAll() {
        List<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT p.*, d.nomdis FROM proveedor p "
                   + "INNER JOIN distrito d ON p.coddis = d.coddis";
        try {
            xcon = objconexion.obtenerConexion();
            st = xcon.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                Proveedor obj = mapProveedor(rs);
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
    public List<Proveedor> findAllCustom() {
        List<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT p.*, d.nomdis FROM proveedor p "
                   + "INNER JOIN distrito d ON p.coddis = d.coddis "
                   + "WHERE p.estprov = 1"; // CORREGIDO
        try {
            xcon = objconexion.obtenerConexion();
            st = xcon.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                Proveedor obj = mapProveedor(rs);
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
    public Proveedor findById(int codigo) {
        Proveedor obj = new Proveedor();
        String sql = "SELECT p.*, d.nomdis FROM proveedor p "
                   + "INNER JOIN distrito d ON p.coddis = d.coddis "
                   + "WHERE p.codprov = ?";
        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setInt(1, codigo);
            rs = pst.executeQuery();
            if (rs.next()) {
                obj = mapProveedor(rs);
            }
        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }
        return obj;
    }

    @Override
    public boolean add(Proveedor obj) {
        boolean res = false;
        String sql = "INSERT INTO proveedor "
                   + "(nomprov,repprov,rucprov,dirprov,telprov,celprov,corprov,estprov,coddis) "
                   + "VALUES (?,?,?,?,?,?,?,?,?)";
        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setString(1, obj.getNombre());
            pst.setString(2, obj.getRepresentante());
            pst.setString(3, obj.getRuc());
            pst.setString(4, obj.getDireccion());
            pst.setString(5, obj.getTelefono());
            pst.setString(6, obj.getCelular());
            pst.setString(7, obj.getCorreo());
            pst.setBoolean(8, obj.getEstado());
            pst.setInt(9, obj.getDistrito().getCodigo());
            res = pst.executeUpdate() == 1;
        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }
        return res;
    }

    @Override
    public boolean update(Proveedor obj) {
        boolean res = false;
        String sql = "UPDATE proveedor SET "
                   + "nomprov=?, repprov=?, rucprov=?, dirprov=?, telprov=?, "
                   + "celprov=?, corprov=?, estprov=?, coddis=? "
                   + "WHERE codprov=?";
        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setString(1, obj.getNombre());
            pst.setString(2, obj.getRepresentante());
            pst.setString(3, obj.getRuc());
            pst.setString(4, obj.getDireccion());
            pst.setString(5, obj.getTelefono());
            pst.setString(6, obj.getCelular());
            pst.setString(7, obj.getCorreo());
            pst.setBoolean(8, obj.getEstado());
            pst.setInt(9, obj.getDistrito().getCodigo());
            pst.setInt(10, obj.getCodigo());
            res = pst.executeUpdate() == 1;
        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }
        return res;
    }

    @Override
    public boolean delete(Proveedor obj) {
        return disable(obj);
    }

    @Override
    public boolean enable(Proveedor obj) {
        return cambiarEstado(obj.getCodigo(), true);
    }

    @Override
    public boolean disable(Proveedor obj) {
        return cambiarEstado(obj.getCodigo(), false);
    }

    private boolean cambiarEstado(int cod, boolean est) {
        boolean res = false;
        String sql = "UPDATE proveedor SET estprov=? WHERE codprov=?";
        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setBoolean(1, est);
            pst.setInt(2, cod);
            res = pst.executeUpdate() == 1;
        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }
        return res;
    }

    private Proveedor mapProveedor(ResultSet rs) throws SQLException {
        Proveedor obj = new Proveedor();
        Distrito dis = new Distrito();

        obj.setCodigo(rs.getInt("codprov"));
        obj.setNombre(rs.getString("nomprov"));
        obj.setRepresentante(rs.getString("repprov"));
        obj.setRuc(rs.getString("rucprov"));
        obj.setDireccion(rs.getString("dirprov"));
        obj.setTelefono(rs.getString("telprov"));
        obj.setCelular(rs.getString("celprov"));
        obj.setCorreo(rs.getString("corprov"));
        obj.setEstado(rs.getBoolean("estprov"));

        dis.setCodigo(rs.getInt("coddis"));
        dis.setNombre(rs.getString("nomdis"));
        obj.setDistrito(dis);

        return obj;
    }
}