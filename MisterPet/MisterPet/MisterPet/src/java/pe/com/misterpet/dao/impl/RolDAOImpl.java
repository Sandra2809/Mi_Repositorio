/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.com.misterpet.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import pe.com.misterpet.bd.Conexion;
import pe.com.misterpet.dao.RolDAO;
import pe.com.misterpet.model.Rol;

/**
 *
 * @author PC
 */
public class RolDAOImpl implements RolDAO {

    private final Conexion objconexion;
    private Connection xcon;
    private PreparedStatement pst;
    private Statement st;
    private ResultSet rs;

    public RolDAOImpl() {
        objconexion = new Conexion();
    }

    @Override
    public List<Rol> findAll() {
        List<Rol> lista = new ArrayList<>();
        String sql = "SELECT * FROM rol";

        try {
            xcon = objconexion.obtenerConexion();
            st = xcon.createStatement();
            rs = st.executeQuery(sql);

            while (rs.next()) {
                Rol r = new Rol();
                r.setCodigo(rs.getInt("codrol"));
                r.setNombre(rs.getString("nomrol"));
                r.setEstado(rs.getBoolean("estrol"));
                lista.add(r);
            }
        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }

        return lista;
    }

    @Override
    public List<Rol> findAllCustom() {
        List<Rol> lista = new ArrayList<>();
        String sql = "SELECT * FROM rol WHERE estrol = 1";

        try {
            xcon = objconexion.obtenerConexion();
            st = xcon.createStatement();
            rs = st.executeQuery(sql);

            while (rs.next()) {
                Rol r = new Rol();
                r.setCodigo(rs.getInt("codrol"));
                r.setNombre(rs.getString("nomrol"));
                r.setEstado(rs.getBoolean("estrol"));
                lista.add(r);
            }
        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }

        return lista;
    }

    @Override
    public Rol findById(int codigo) {
        Rol r = new Rol();
        String sql = "SELECT * FROM rol WHERE codrol = ?";

        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setInt(1, codigo);
            rs = pst.executeQuery();

            if (rs.next()) {
                r.setCodigo(rs.getInt("codrol"));
                r.setNombre(rs.getString("nomrol"));
                r.setEstado(rs.getBoolean("estrol"));
            }
        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }

        return r;
    }

    @Override
    public boolean add(Rol r) {
        boolean ok = false;
        String sql = "INSERT INTO rol(nomrol, estrol) VALUES (?, ?)";

        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);

            pst.setString(1, r.getNombre());
            pst.setBoolean(2, r.getEstado());

            ok = pst.executeUpdate() == 1;

        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }

        return ok;
    }

    @Override
    public boolean update(Rol r) {
        boolean ok = false;
        String sql = "UPDATE rol SET nomrol = ?, estrol = ? WHERE codrol = ?";

        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);

            pst.setString(1, r.getNombre());
            pst.setBoolean(2, r.getEstado());
            pst.setInt(3, r.getCodigo());

            ok = pst.executeUpdate() == 1;

        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }

        return ok;
    }

    @Override
    public boolean delete(Rol r) {
        boolean ok = false;
        String sql = "UPDATE rol SET estrol = 0 WHERE codrol = ?";

        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setInt(1, r.getCodigo());

            ok = pst.executeUpdate() == 1;

        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }

        return ok;
    }

    @Override
    public boolean enable(Rol r) {
        boolean ok = false;
        String sql = "UPDATE rol SET estrol = 1 WHERE codrol = ?";

        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setInt(1, r.getCodigo());

            ok = pst.executeUpdate() == 1;

        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }

        return ok;
    }

    @Override
    public boolean disable(Rol r) {
        boolean ok = false;
        String sql = "UPDATE rol SET estrol = 0 WHERE codrol = ?";

        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setInt(1, r.getCodigo());

            ok = pst.executeUpdate() == 1;

        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }

        return ok;
    }

}
