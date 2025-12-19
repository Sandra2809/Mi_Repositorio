package pe.com.misterpet.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import pe.com.misterpet.bd.Conexion;
import pe.com.misterpet.dao.CategoriaDAO;
import pe.com.misterpet.model.Categoria;


public class CategoriaDAOImpl implements CategoriaDAO{
    private final Conexion objconexion;
    private Connection xcon;
    private Statement st;
    private PreparedStatement pst;
    private ResultSet rs;

    public CategoriaDAOImpl() {
        this.objconexion = new Conexion();
    }

    @Override
    public List<Categoria> findAll() {
        List<Categoria> lista=new ArrayList<>();
        String sql="select * from categoria";
        try {
            xcon=objconexion.obtenerConexion();
            st=xcon.createStatement();
            rs=st.executeQuery(sql);
            while(rs.next()) {
                Categoria obj=new Categoria();
                obj.setCodigo(rs.getInt("codcat"));
                obj.setNombre(rs.getString("nomcat"));
                obj.setEstado(rs.getBoolean("estcat"));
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
    public List<Categoria> findAllCustom() {
        List<Categoria> lista=new ArrayList<>();
        String sql="select * from categoria where estcat=1";
        try {
            xcon=objconexion.obtenerConexion();
            st=xcon.createStatement();
            rs=st.executeQuery(sql);
            while(rs.next()) {
                Categoria obj=new Categoria();
                obj.setCodigo(rs.getInt("codcat"));
                obj.setNombre(rs.getString("nomcat"));
                obj.setEstado(rs.getBoolean("estcat"));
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
    public Categoria findById(int codigo) {
        Categoria obj=new Categoria();
        String sql="select * from categoria where codcat=?";
        try {
            xcon=objconexion.obtenerConexion();
            pst=xcon.prepareStatement(sql);
            pst.setInt(1, codigo);
            rs=pst.executeQuery();
            while(rs.next()) {
                obj.setCodigo(rs.getInt("codcat"));
                obj.setNombre(rs.getString("nomcat"));
                obj.setEstado(rs.getBoolean("estcat"));
            }
        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }
        return obj;
    }

    @Override
    public boolean add(Categoria obj) {
        boolean resultado=false;
        String sql="insert into categoria(nomcat,estcat) values(?,?)";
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
    public boolean update(Categoria obj) {
        boolean resultado=false;
        String sql="update categoria set nomcat=?,estcat=? where codcat=?";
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
    public boolean delete(Categoria obj) {
        boolean resultado=false;
        String sql="update categoria set estcat=0 where codcat=?";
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
    public boolean enable(Categoria obj) {
        boolean resultado=false;
        String sql="update categoria set estcat=1 where codcat=?";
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
    public boolean disable(Categoria obj) {
        boolean resultado=false;
        String sql="update categoria set estcat=0 where codcat=?";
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
