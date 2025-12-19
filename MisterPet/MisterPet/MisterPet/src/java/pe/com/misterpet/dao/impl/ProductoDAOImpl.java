package pe.com.misterpet.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import pe.com.misterpet.bd.Conexion;
import pe.com.misterpet.dao.ProductoDAO;
import pe.com.misterpet.model.Categoria;
import pe.com.misterpet.model.Marca;
import pe.com.misterpet.model.Producto;
import pe.com.misterpet.model.TipoMascota;

/**
 *
 * @author enriq
 */
public class ProductoDAOImpl implements ProductoDAO{
    private final Conexion objconexion;
    private Connection xcon;
    private Statement st;
    private PreparedStatement pst;
    private ResultSet rs;

    public ProductoDAOImpl() {
        this.objconexion = new Conexion();
    }

    @Override
    public List<Producto> findAll() {
        List<Producto> lista = new ArrayList<>();
        String sql = "select p.codpro,p.nompro,p.despro,p.prepro,p.canpro,p.fecing,"
                + "p.estpro,m.codmar,m.nommar,c.codcat,c.nomcat,t.codtipm,t.nomtipm from producto p "
                + "inner join marca m on p.codmar=m.codmar inner join categoria c "
                + "on p.codcat=c.codcat inner join tipomascota t on p.codtipm=t.codtipm";
        try {
            xcon = objconexion.obtenerConexion();
            st = xcon.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                Producto obj = new Producto();
                Marca objmar = new Marca();
                Categoria objcat = new Categoria();
                TipoMascota objtipm = new TipoMascota();
                obj.setCodigo(rs.getInt("codpro"));
                obj.setNombre(rs.getString("nompro"));
                obj.setDescripcion(rs.getString("despro"));
                obj.setFechaingreso(rs.getDate("fecing"));
                obj.setPrecio(rs.getDouble("prepro"));
                obj.setCantidad(rs.getInt("canpro"));
                obj.setEstado(rs.getBoolean("estpro"));

                objmar.setCodigo(rs.getInt("codmar"));
                objmar.setNombre(rs.getString("nommar"));
                obj.setMarca(objmar);

                objcat.setCodigo(rs.getInt("codcat"));
                objcat.setNombre(rs.getString("nomcat"));
                obj.setCategoria(objcat);
                
                objtipm.setCodigo(rs.getInt("codtipm"));
                objtipm.setNombre(rs.getString("nomtipm"));
                obj.setTipomascota(objtipm);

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
    public List<Producto> findAllCustom() {
        List<Producto> lista = new ArrayList<>();
        String sql = "select p.codpro,p.nompro,p.despro,p.prepro,p.canpro,p.fecing,"
                + "p.estpro,m.codmar,m.nommar,c.codcat,c.nomcat,t.codtipm,t.nomtipm from producto p "
                + "inner join marca m on p.codmar=m.codmar inner join categoria c "
                + "on p.codcat=c.codcat inner join tipomascota t on p.codtipm=t.codtipm where p.estpro=1";
        try {
            xcon = objconexion.obtenerConexion();
            st = xcon.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                Producto obj = new Producto();
                Marca objmar = new Marca();
                Categoria objcat = new Categoria();
                TipoMascota objtipm = new TipoMascota();
                obj.setCodigo(rs.getInt("codpro"));
                obj.setNombre(rs.getString("nompro"));
                obj.setDescripcion(rs.getString("despro"));
                obj.setFechaingreso(rs.getDate("fecing"));
                obj.setPrecio(rs.getDouble("prepro"));
                obj.setCantidad(rs.getInt("canpro"));
                obj.setEstado(rs.getBoolean("estpro"));

                objmar.setCodigo(rs.getInt("codmar"));
                objmar.setNombre(rs.getString("nommar"));
                obj.setMarca(objmar);

                objcat.setCodigo(rs.getInt("codcat"));
                objcat.setNombre(rs.getString("nomcat"));
                obj.setCategoria(objcat);
                
                objtipm.setCodigo(rs.getInt("codtipm"));
                objtipm.setNombre(rs.getString("nomtipm"));
                obj.setTipomascota(objtipm);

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
    public Producto findById(int codigo) {
        Producto lista = new Producto();
        String sql = "select p.codpro,p.nompro,p.despro,p.prepro,p.canpro,p.fecing,"
                + "p.estpro,m.codmar,m.nommar,c.codcat,c.nomcat,t.codtipm,t.nomtipm from producto p "
                + "inner join marca m on p.codmar=m.codmar inner join categoria c "
                + "on p.codcat=c.codcat inner join tipomascota t on p.codtipm=t.codtipm where p.codpro=?";
        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setInt(1, codigo);
            rs = pst.executeQuery();
            while (rs.next()) {
                Marca objmar = new Marca();
                Categoria objcat = new Categoria();
                TipoMascota objtipm = new TipoMascota();
                lista.setCodigo(rs.getInt("codpro"));
                lista.setNombre(rs.getString("nompro"));
                lista.setDescripcion(rs.getString("despro"));
                lista.setFechaingreso(rs.getDate("fecing"));
                lista.setPrecio(rs.getDouble("prepro"));
                lista.setCantidad(rs.getInt("canpro"));
                lista.setEstado(rs.getBoolean("estpro"));

                objmar.setCodigo(rs.getInt("codmar"));
                objmar.setNombre(rs.getString("nommar"));
                lista.setMarca(objmar);

                objcat.setCodigo(rs.getInt("codcat"));
                objcat.setNombre(rs.getString("nomcat"));
                lista.setCategoria(objcat);
                
                objtipm.setCodigo(rs.getInt("codtipm"));
                objtipm.setNombre(rs.getString("nomtipm"));
                lista.setTipomascota(objtipm);

            }
        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }
        return lista;
    }

    @Override
    public boolean add(Producto obj) {
        boolean resultado = false;
        String sql = "insert into producto(nompro,despro,fecing,prepro,canpro,estpro,"
                + "codmar,codcat,codtipm) values(?,?,?,?,?,?,?,?,?)";
        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setString(1, obj.getNombre());
            pst.setString(2, obj.getDescripcion());
            pst.setDate(3, new java.sql.Date(obj.getFechaingreso().getTime()));
            pst.setDouble(4, obj.getPrecio());
            pst.setInt(5, obj.getCantidad());
            pst.setBoolean(6, obj.getEstado());
            pst.setInt(7, obj.getMarca().getCodigo());
            pst.setInt(8, obj.getCategoria().getCodigo());
            pst.setInt(9, obj.getTipomascota().getCodigo());
            //ejecutamos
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
    public boolean update(Producto obj) {
        boolean resultado = false;
        String sql = "update producto set nompro=?,despro=?,fecing=?,prepro=?,canpro=?,"
                + "estpro=?,codmar=?,codcat=?,codtipm=? where codpro=?";
        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setString(1, obj.getNombre());
            pst.setString(2, obj.getDescripcion());
            pst.setDate(3, new java.sql.Date(obj.getFechaingreso().getTime()));
            pst.setDouble(4, obj.getPrecio());
            pst.setInt(5, obj.getCantidad());
            pst.setBoolean(6, obj.getEstado());
            pst.setInt(7, obj.getMarca().getCodigo());
            pst.setInt(8, obj.getCategoria().getCodigo());
            pst.setInt(9, obj.getTipomascota().getCodigo());
            pst.setInt(10, obj.getCodigo());
            //ejecutamos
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
    public boolean delete(Producto obj) {
        boolean resultado = false;
        String sql = "update producto set estpro=0 where codpro=?";
        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setInt(1, obj.getCodigo());
            //ejecutamos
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
    public boolean enable(Producto obj) {
        boolean resultado = false;
        String sql = "update producto set estpro=1 where codpro=?";
        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setInt(1, obj.getCodigo());
            //ejecutamos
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
    public boolean disable(Producto obj) {
        boolean resultado = false;
        String sql = "update producto set estpro=0 where codpro=?";
        try {
            xcon = objconexion.obtenerConexion();
            pst = xcon.prepareStatement(sql);
            pst.setInt(1, obj.getCodigo());
            //ejecutamos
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
