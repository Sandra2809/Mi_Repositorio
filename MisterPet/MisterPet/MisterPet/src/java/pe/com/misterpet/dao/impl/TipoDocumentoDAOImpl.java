/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.com.misterpet.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import pe.com.misterpet.bd.Conexion;
import pe.com.misterpet.dao.TipoDocumentoDAO;
import pe.com.misterpet.model.TipoDocumento;

/**
 *
 * @author enriq
 */
public class TipoDocumentoDAOImpl implements TipoDocumentoDAO{
    private final Conexion objconexion;
    private Connection xcon;
    private Statement st;
    private PreparedStatement pst;
    private ResultSet rs;
    
    public TipoDocumentoDAOImpl() {
        this.objconexion = new Conexion();
    }

    @Override
    public List<TipoDocumento> findAll() {
        List<TipoDocumento> lista=new ArrayList<>();
        String sql="select * from tipodocumento";
        try {
            xcon=objconexion.obtenerConexion();
            st=xcon.createStatement();
            rs=st.executeQuery(sql);
            while(rs.next()) {
                TipoDocumento obj=new TipoDocumento();
                obj.setCodigo(rs.getInt("codtipd"));
                obj.setNombre(rs.getString("nomtipd"));
                obj.setEstado(rs.getBoolean("esttipd"));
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
    public List<TipoDocumento> findAllCustom() {
        List<TipoDocumento> lista=new ArrayList<>();
        String sql="select * from tipodocumento where esttipd=1";
        try {
            xcon=objconexion.obtenerConexion();
            st=xcon.createStatement();
            rs=st.executeQuery(sql);
            while(rs.next()) {
                TipoDocumento obj=new TipoDocumento();
                obj.setCodigo(rs.getInt("codtipd"));
                obj.setNombre(rs.getString("nomtipd"));
                obj.setEstado(rs.getBoolean("esttipd"));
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
    public TipoDocumento findById(int codigo) {
        TipoDocumento obj=new TipoDocumento();
        String sql="select * from tipodocumento where codtipd=?";
        try {
            xcon=objconexion.obtenerConexion();
            pst=xcon.prepareStatement(sql);
            pst.setInt(1, codigo);
            rs=pst.executeQuery();
            while(rs.next()) {
                obj.setCodigo(rs.getInt("codtipd"));
                obj.setNombre(rs.getString("nomtipd"));
                obj.setEstado(rs.getBoolean("esttipd"));
            }
        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }
        return obj;
    }

    @Override
    public boolean add(TipoDocumento obj) {
        boolean resultado=false;
        String sql="insert into tipodocumento(nomtipd,esttipd) values(?,?)";
        try { 
            xcon=objconexion.obtenerConexion();
            pst=xcon.prepareStatement(sql);
            pst.setString(1, obj.getNombre());
            pst.setBoolean(2, obj.isEstado());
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
    public boolean update(TipoDocumento obj) {
        boolean resultado=false;
        String sql="update tipodocumento set nomtipd=?,esttipd=? where codtipd=?";
        try { 
            xcon=objconexion.obtenerConexion();
            pst=xcon.prepareStatement(sql);
            pst.setString(1, obj.getNombre());
            pst.setBoolean(2, obj.isEstado());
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
    public boolean delete(TipoDocumento obj) {
        boolean resultado=false;
        String sql="update tipodocumento set esttipd=0 where codtipd=?";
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
    public boolean enable(TipoDocumento obj) {
        boolean resultado=false;
        String sql="update tipodocumento set esttipd=1 where codtipd=?";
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
    public boolean disable(TipoDocumento obj) {
        boolean resultado=false;
        String sql="update tipodocumento set esttipd=0 where codtipd=?";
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
