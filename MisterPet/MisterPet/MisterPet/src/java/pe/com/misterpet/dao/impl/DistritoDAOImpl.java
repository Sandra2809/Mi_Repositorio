package pe.com.misterpet.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import pe.com.misterpet.bd.Conexion;
import pe.com.misterpet.dao.DistritoDAO;
import pe.com.misterpet.model.Distrito;



public class DistritoDAOImpl implements DistritoDAO {

    private final Conexion objconexion;
    private Connection xcon;
    private Statement st;
    private PreparedStatement pst;
    private ResultSet rs;

    public DistritoDAOImpl() {
        this.objconexion = new Conexion();
    }

    @Override
    public List<Distrito> findAll() {
        List<Distrito> lista = new ArrayList<>();
        String sql = "SELECT * FROM distrito";

        try {
            xcon = objconexion.obtenerConexion();
            st = xcon.createStatement();
            rs = st.executeQuery(sql);

            while (rs.next()) {
                Distrito obj = new Distrito();
                obj.setCodigo(rs.getInt("coddis"));
                obj.setNombre(rs.getString("nomdis"));
                obj.setEstado(rs.getBoolean("estdis"));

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
    public List<Distrito> findAllCustom() {
        List<Distrito> lista = new ArrayList<>();
        String sql = "SELECT * FROM distrito WHERE estdis = 1";

        try {
            xcon = objconexion.obtenerConexion();
            st = xcon.createStatement();
            rs = st.executeQuery(sql);

            while (rs.next()) {
                Distrito obj = new Distrito();
                obj.setCodigo(rs.getInt("coddis"));
                obj.setNombre(rs.getString("nomdis"));
                obj.setEstado(rs.getBoolean("estdis"));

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
    public Distrito findById(int codigo) {
        Distrito obj = new Distrito();
        String sql = "SELECT * FROM distrito WHERE coddis = ?";

        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setInt(1, codigo);
            rs = pst.executeQuery();

            while (rs.next()) {
                obj.setCodigo(rs.getInt("coddis"));
                obj.setNombre(rs.getString("nomdis"));
                obj.setEstado(rs.getBoolean("estdis"));
            }

        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }

        return obj;
    }

    @Override
    public boolean add(Distrito obj) {
        boolean resultado = false;
        String sql = "INSERT INTO distrito(nomdis, estdis) VALUES (?, ?)";

        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setString(1, obj.getNombre());
            pst.setBoolean(2, obj.getEstado());

            int res = pst.executeUpdate();
            resultado = res == 1;

        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }

        return resultado;
    }

    @Override
    public boolean update(Distrito obj) {
        boolean resultado = false;
        String sql = "UPDATE distrito SET nomdis = ?, estdis = ? WHERE coddis = ?";

        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setString(1, obj.getNombre());
            pst.setBoolean(2, obj.getEstado());
            pst.setInt(3, obj.getCodigo());

            int res = pst.executeUpdate();
            resultado = res == 1;

        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }

        return resultado;
    }

    @Override
    public boolean delete(Distrito obj) {
        boolean resultado = false;
        String sql = "UPDATE distrito SET estdis = 0 WHERE coddis = ?";

        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setInt(1, obj.getCodigo());

            int res = pst.executeUpdate();
            resultado = res == 1;

        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }

        return resultado;
    }

    @Override
    public boolean enable(Distrito obj) {
        boolean resultado = false;
        String sql = "UPDATE distrito SET estdis = 1 WHERE coddis = ?";

        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setInt(1, obj.getCodigo());

            int res = pst.executeUpdate();
            resultado = res == 1;

        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }

        return resultado;
    }

    @Override
    public boolean disable(Distrito obj) {
        boolean resultado = false;
        String sql = "UPDATE distrito SET estdis = 0 WHERE coddis = ?";

        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setInt(1, obj.getCodigo());

            int res = pst.executeUpdate();
            resultado = res == 1;

        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }

        return resultado;
    }
}
