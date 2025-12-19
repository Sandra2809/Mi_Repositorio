/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.com.misterpet.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import pe.com.misterpet.bd.Conexion;
import pe.com.misterpet.dao.TipoMascotaDAO;
import pe.com.misterpet.model.TipoMascota;

/**
 *
 * @author enriq
 */
public class TipoMascotaDAOImpl implements TipoMascotaDAO{
    private final Conexion objconexion;
    private Connection xcon;
    private Statement st;
    private PreparedStatement pst;
    private ResultSet rs;
    
    public TipoMascotaDAOImpl() {
        this.objconexion = new Conexion();
    }

    @Override
    public List<TipoMascota> findAll() {
        List<TipoMascota> lista=new ArrayList<>();
        String sql="select * from tipomascota";
        try {
            xcon=objconexion.obtenerConexion();
            st=xcon.createStatement();
            rs=st.executeQuery(sql);
            while(rs.next()) {
                TipoMascota obj=new TipoMascota();
                obj.setCodigo(rs.getInt("codtipm"));
                obj.setNombre(rs.getString("nomtipm"));
                obj.setEstado(rs.getBoolean("esttipm"));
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
    public List<TipoMascota> findAllCustom() {
        List<TipoMascota> lista=new ArrayList<>();
        String sql="select * from tipomascota where esttipm=1";
        try {
            xcon=objconexion.obtenerConexion();
            st=xcon.createStatement();
            rs=st.executeQuery(sql);
            while(rs.next()) {
                TipoMascota obj=new TipoMascota();
                obj.setCodigo(rs.getInt("codtipm"));
                obj.setNombre(rs.getString("nomtipm"));
                obj.setEstado(rs.getBoolean("esttipm"));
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
    public TipoMascota findById(int codigo) {
        TipoMascota obj=new TipoMascota();
        String sql="select * from tipomascota where codtipm=?";
        try {
            xcon=objconexion.obtenerConexion();
            pst=xcon.prepareStatement(sql);
            pst.setInt(1, codigo);
            rs=pst.executeQuery();
            while(rs.next()) {
                obj.setCodigo(rs.getInt("codtipm"));
                obj.setNombre(rs.getString("nomtipm"));
                obj.setEstado(rs.getBoolean("esttipm"));
            }
        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }
        return obj;
    }

    @Override
    public boolean add(TipoMascota obj) {
        boolean resultado=false;
        String sql="insert into tipomascota(nomtipm,esttipm) values(?,?)";
        try { 
            xcon=objconexion.obtenerConexion();
            pst=xcon.prepareStatement(sql);
            pst.setString(1, obj.getNombre());
            pst.setBoolean(2, obj.getEstado());
            int res=pst.executeUpdate();
            resultado = res==1;
        }catch (SQLException ex) {
            System.out.println(ex.toString());
        }finally {
            objconexion.cerrarConexion(xcon);
        }
        return resultado;
    }

    @Override
    public boolean update(TipoMascota obj) {
        boolean resultado=false;
        String sql="update tipomascota set nomtipm=?,esttipm=? where codtipm=?";
        try { 
            xcon=objconexion.obtenerConexion();
            pst=xcon.prepareStatement(sql);
            pst.setString(1, obj.getNombre());
            pst.setBoolean(2, obj.getEstado());
            pst.setInt(3, obj.getCodigo());
            int res=pst.executeUpdate();
            resultado = res==1;
        }catch (SQLException ex) {
            System.out.println(ex.toString());
        }finally {
            objconexion.cerrarConexion(xcon);
        }
        return resultado;
    }

    @Override
    public boolean delete(TipoMascota obj) {
        boolean resultado=false;
        String sql="update tipomascota set esttipm=0 where codtipm=?";
        try { 
            xcon=objconexion.obtenerConexion();
            pst=xcon.prepareStatement(sql);
            pst.setInt(1, obj.getCodigo());
            int res=pst.executeUpdate();
            resultado = res==1;
        }catch (SQLException ex) {
            System.out.println(ex.toString());
        }finally {
            objconexion.cerrarConexion(xcon);
        }
        return resultado;

    }

    @Override
    public boolean enable(TipoMascota obj) {
        boolean resultado=false;
        String sql="update tipomascota set esttipm=1 where codtipm=?";
        try { 
            xcon=objconexion.obtenerConexion();
            pst=xcon.prepareStatement(sql);
            pst.setInt(1, obj.getCodigo());
            int res=pst.executeUpdate();
            resultado = res==1;
        }catch (SQLException ex) {
            System.out.println(ex.toString());
        }finally {
            objconexion.cerrarConexion(xcon);
        }
        return resultado;
    }

    @Override
    public boolean disable(TipoMascota obj) {
        boolean resultado=false;
        String sql="update tipomascota set esttipm=0 where codtipm=?";
        try { 
            xcon=objconexion.obtenerConexion();
            pst=xcon.prepareStatement(sql);
            pst.setInt(1, obj.getCodigo());
            int res=pst.executeUpdate();
            resultado = res==1;
        }catch (SQLException ex) {
            System.out.println(ex.toString());
        }finally {
            objconexion.cerrarConexion(xcon);
        }
        return resultado;
    }
}
