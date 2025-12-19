package pe.com.misterpet.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import pe.com.misterpet.bd.Conexion;
import pe.com.misterpet.dao.EmpleadoDAO;
import pe.com.misterpet.model.Distrito;
import pe.com.misterpet.model.Empleado;
    import pe.com.misterpet.model.Rol;
import pe.com.misterpet.model.Sexo;
import pe.com.misterpet.model.TipoDocumento;

public class EmpleadoDAOImpl implements EmpleadoDAO {

          private Conexion objconexion;
          private Connection xcon;
          private Statement st;
          private PreparedStatement pst;
          private CallableStatement cst;
          private ResultSet rs;

          public EmpleadoDAOImpl() {
                    objconexion = new Conexion();
          }

          // LISTAR TODOS (estemp = 1)
          @Override
          public List<Empleado> findAll() {
                    List<Empleado> lista = new ArrayList<>();

                    String sql = "SELECT e.codemp, e.nomemp, e.apepemp, e.apememp, e.docemp, e.fecemp, "
                            + "e.diremp, e.telemp, e.celemp, e.coremp, e.usuemp, e.claemp, e.estemp, "
                            + "d.coddis, d.nomdis, r.codrol, r.nomrol, s.codsex, s.nomsex, "
                            + "t.codtipd, t.nomtipd "
                            + "FROM empleado e "
                            + "INNER JOIN distrito d ON e.coddis = d.coddis "
                            + "INNER JOIN rol r ON e.codrol = r.codrol "
                            + "INNER JOIN sexo s ON e.codsex = s.codsex "
                            + "INNER JOIN tipodocumento t ON e.codtipd = t.codtipd "
                            + "order by e.codemp asc";

                    try {
                              xcon = objconexion.obtenerConexion();
                              st = xcon.createStatement();
                              rs = st.executeQuery(sql);

                              while (rs.next()) {
                                        Empleado emp = new Empleado();
                                        Distrito dis = new Distrito();
                                        Rol rol = new Rol();
                                        Sexo sexo = new Sexo();
                                        TipoDocumento tipodoc = new TipoDocumento();

                                        emp.setCodigo(rs.getInt("codemp"));
                                        emp.setNombre(rs.getString("nomemp"));
                                        emp.setApellidopaterno(rs.getString("apepemp"));
                                        emp.setApellidomaterno(rs.getString("apememp"));
                                        emp.setDocumento(rs.getString("docemp"));
                                        emp.setFecha(rs.getDate("fecemp"));
                                        emp.setDireccion(rs.getString("diremp"));
                                        emp.setTelefono(rs.getString("telemp"));
                                        emp.setCelular(rs.getString("celemp"));
                                        emp.setCorreo(rs.getString("coremp"));
                                        emp.setUsuario(rs.getString("usuemp"));
                                        emp.setClave(rs.getString("claemp"));
                                        emp.setEstado(rs.getBoolean("estemp"));

                                        dis.setCodigo(rs.getInt("coddis"));
                                        dis.setNombre(rs.getString("nomdis"));
                                        emp.setDistrito(dis);

                                        rol.setCodigo(rs.getInt("codrol"));
                                        rol.setNombre(rs.getString("nomrol"));
                                        emp.setRol(rol);

                                        sexo.setCodigo(rs.getInt("codsex"));
                                        sexo.setNombre(rs.getString("nomsex"));
                                        emp.setSexo(sexo);

                                        tipodoc.setCodigo(rs.getInt("codtipd"));
                                        tipodoc.setNombre(rs.getString("nomtipd"));
                                        emp.setTipodocumento(tipodoc);

                                        lista.add(emp);
                              }

                    } catch (SQLException e) {
                              System.out.println("ERROR findAll(): " + e);
                    } finally {
                              objconexion.cerrarConexion(xcon);
                    }

                    return lista;
          }

          // LISTAR INACTIVOS (estemp = 0)
          @Override
          public List<Empleado> findAllCustom() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "select e.codemp,e.nomemp,e.apepemp,e.apememp,e.docemp,e.fecemp,e.diremp,"
        + "e.telemp,e.celemp,e.coremp,e.usuemp,e.claemp,e.estemp,"
        + "d.coddis,d.nomdis,r.codrol,r.nomrol,s.codsex,s.nomsex,t.codtipd,t.nomtipd "
        + "from empleado e "
        + "inner join distrito d on e.coddis=d.coddis "
        + "inner join rol r on e.codrol=r.codrol "
        + "inner join sexo s on e.codsex=s.codsex "
        + "inner join tipodocumento t on e.codtipd=t.codtipd "
        + "where e.estemp=1 "
        + "order by e.codemp asc";
        try {
            xcon = objconexion.obtenerConexion();
            st = xcon.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                Empleado obj = new Empleado();
                Distrito objdis = new Distrito();
                Rol objrol = new Rol();
                Sexo objsex = new Sexo();
                TipoDocumento objtipd = new TipoDocumento();

                obj.setCodigo(rs.getInt("codemp"));
                obj.setNombre(rs.getString("nomemp"));
                obj.setApellidopaterno(rs.getString("apepemp"));
                obj.setApellidomaterno(rs.getString("apememp"));
                obj.setDocumento(rs.getString("docemp"));
                obj.setFecha(rs.getDate("fecemp"));
                obj.setDireccion(rs.getString("diremp"));
                obj.setTelefono(rs.getString("telemp"));
                obj.setCelular(rs.getString("celemp"));
                obj.setCorreo(rs.getString("coremp"));
                obj.setUsuario(rs.getString("usuemp"));
                obj.setClave(rs.getString("claemp"));
                obj.setEstado(rs.getBoolean("estemp"));

                objdis.setCodigo(rs.getInt("coddis"));
                objdis.setNombre(rs.getString("nomdis"));
                obj.setDistrito(objdis);

                objrol.setCodigo(rs.getInt("codrol"));
                objrol.setNombre(rs.getString("nomrol"));
                obj.setRol(objrol);

                objsex.setCodigo(rs.getInt("codsex"));
                objsex.setNombre(rs.getString("nomsex"));
                obj.setSexo(objsex);

                objtipd.setCodigo(rs.getInt("codtipd"));
                objtipd.setNombre(rs.getString("nomtipd"));
                obj.setTipodocumento(objtipd);

                lista.add(obj);
            }
        } catch (SQLException ex) {
            System.out.println(ex.toString());
        } finally {
            objconexion.cerrarConexion(xcon);
        }
        return lista;
    }

          // BUSCAR POR ID
          @Override
          public Empleado findById(int codigo) {
                    Empleado emp = new Empleado();

                    String sql = "SELECT e.codemp, e.nomemp, e.apepemp, e.apememp, e.docemp, e.fecemp, "
                            + "e.diremp, e.telemp, e.celemp, e.coremp, e.usuemp, e.claemp, e.estemp, "
                            + "d.coddis, d.nomdis, r.codrol, r.nomrol, s.codsex, s.nomsex, t.codtipd, t.nomtipd "
                            + "FROM empleado e "
                            + "INNER JOIN distrito d ON e.coddis = d.coddis "
                            + "INNER JOIN rol r ON e.codrol = r.codrol "
                            + "INNER JOIN sexo s ON e.codsex = s.codsex "
                            + "INNER JOIN tipodocumento t ON e.codtipd = t.codtipd "
                            + "WHERE e.codemp = ?";

                    try {
                              xcon = objconexion.obtenerConexion();
                              pst = xcon.prepareStatement(sql);
                              pst.setInt(1, codigo);
                              rs = pst.executeQuery();

                              if (rs.next()) {
                                        Distrito dis = new Distrito();
                                        Rol rol = new Rol();
                                        Sexo sexo = new Sexo();
                                        TipoDocumento tipodoc = new TipoDocumento();

                                        emp.setCodigo(rs.getInt("codemp"));
                                        emp.setNombre(rs.getString("nomemp"));
                                        emp.setApellidopaterno(rs.getString("apepemp"));
                                        emp.setApellidomaterno(rs.getString("apememp"));
                                        emp.setDocumento(rs.getString("docemp"));
                                        emp.setFecha(rs.getDate("fecemp"));
                                        emp.setDireccion(rs.getString("diremp"));
                                        emp.setTelefono(rs.getString("telemp"));
                                        emp.setCelular(rs.getString("celemp"));
                                        emp.setCorreo(rs.getString("coremp"));
                                        emp.setUsuario(rs.getString("usuemp"));
                                        emp.setClave(rs.getString("claemp"));
                                        emp.setEstado(rs.getBoolean("estemp"));

                                        dis.setCodigo(rs.getInt("coddis"));
                                        dis.setNombre(rs.getString("nomdis"));
                                        emp.setDistrito(dis);

                                        rol.setCodigo(rs.getInt("codrol"));
                                        rol.setNombre(rs.getString("nomrol"));
                                        emp.setRol(rol);

                                        sexo.setCodigo(rs.getInt("codsex"));
                                        sexo.setNombre(rs.getString("nomsex"));
                                        emp.setSexo(sexo);

                                        tipodoc.setCodigo(rs.getInt("codtipd"));
                                        tipodoc.setNombre(rs.getString("nomtipd"));
                                        emp.setTipodocumento(tipodoc);
                              }

                    } catch (SQLException e) {
                              System.out.println("ERROR findById(): " + e);
                    } finally {
                              objconexion.cerrarConexion(xcon);
                    }

                    return emp;
          }

          // AGREGAR EMPLEADO
          @Override
          public boolean add(Empleado obj) {
                    boolean resultado = false;

                    String sql = "INSERT INTO empleado(nomemp, apepemp, apememp, docemp, fecemp, "
                            + "diremp, telemp, celemp, coremp, usuemp, claemp, estemp, coddis, codrol, codsex, codtipd) "
                            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

                    try {
                              xcon = objconexion.obtenerConexion();
                              pst = xcon.prepareStatement(sql);

                              pst.setString(1, obj.getNombre());
                              pst.setString(2, obj.getApellidopaterno());
                              pst.setString(3, obj.getApellidomaterno());
                              pst.setString(4, obj.getDocumento());
                              pst.setDate(5, new java.sql.Date(obj.getFecha().getTime()));
                              pst.setString(6, obj.getDireccion());
                              pst.setString(7, obj.getTelefono());
                              pst.setString(8, obj.getCelular());
                              pst.setString(9, obj.getCorreo());
                              pst.setString(10, obj.getUsuario());
                              pst.setString(11, obj.getClave());
                              pst.setBoolean(12, obj.getEstado());
                              pst.setInt(13, obj.getDistrito().getCodigo());
                              pst.setInt(14, obj.getRol().getCodigo());
                              pst.setInt(15, obj.getSexo().getCodigo());
                              pst.setInt(16, obj.getTipodocumento().getCodigo());

                              resultado = pst.executeUpdate() == 1;

                    } catch (SQLException e) {
                              System.out.println("ERROR add(): " + e);
                    } finally {
                              objconexion.cerrarConexion(xcon);
                    }

                    return resultado;
          }

          // ACTUALIZAR EMPLEADO
          @Override
          public boolean update(Empleado obj) {
                    boolean resultado = false;

                    String sql = "UPDATE empleado SET nomemp=?, apepemp=?, apememp=?, docemp=?, fecemp=?, "
                            + "diremp=?, telemp=?, celemp=?, coremp=?, usuemp=?, claemp=?, estemp=?, "
                            + "coddis=?, codrol=?, codsex=?, codtipd=? WHERE codemp=?";

                    try {
                              xcon = objconexion.obtenerConexion();
                              pst = xcon.prepareStatement(sql);

                              pst.setString(1, obj.getNombre());
                              pst.setString(2, obj.getApellidopaterno());
                              pst.setString(3, obj.getApellidomaterno());
                              pst.setString(4, obj.getDocumento());
                              pst.setDate(5, new java.sql.Date(obj.getFecha().getTime()));
                              pst.setString(6, obj.getDireccion());
                              pst.setString(7, obj.getTelefono());
                              pst.setString(8, obj.getCelular());
                              pst.setString(9, obj.getCorreo());
                              pst.setString(10, obj.getUsuario());
                              pst.setString(11, obj.getClave());
                              pst.setBoolean(12, obj.getEstado());
                              pst.setInt(13, obj.getDistrito().getCodigo());
                              pst.setInt(14, obj.getRol().getCodigo());
                              pst.setInt(15, obj.getSexo().getCodigo());
                              pst.setInt(16, obj.getTipodocumento().getCodigo());
                              pst.setInt(17, obj.getCodigo());

                              resultado = pst.executeUpdate() == 1;

                    } catch (SQLException e) {
                              System.out.println("ERROR update(): " + e);
                    } finally {
                              objconexion.cerrarConexion(xcon);
                    }

                    return resultado;
          }

          // DESHABILITAR EMPLEADO (estemp = 0)
          @Override
            public boolean delete(Empleado obj) {
                boolean resultado = false;
                String sql = "update empleado set estemp=0 where codemp=?";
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

          // HABILITAR EMPLEADO (estemp = 1)
          @Override
            public boolean enable(Empleado obj) {
                boolean resultado = false;
                String sql = "update empleado set estemp=1 where codemp=?";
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
            public boolean disable(Empleado obj) {
                boolean resultado = false;
                String sql = "update empleado set estemp=0 where codemp=?";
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

          // LOGIN (VALIDAR USUARIO)
          @Override
          public List<Empleado> login(Empleado obj) {
                    List<Empleado> lista = new ArrayList<>();

                    String sql = "{call sp_ValidarUsuario(?,?)}";

                    try {
                              xcon = objconexion.obtenerConexion();
                              cst = xcon.prepareCall(sql);

                              cst.setString(1, obj.getUsuario());
                              cst.setString(2, obj.getClave());

                              rs = cst.executeQuery();

                              while (rs.next()) {
                                        Empleado emp = new Empleado();
                                        Rol rol = new Rol();

                                        emp.setCodigo(rs.getInt("codemp"));
                                        emp.setNombre(rs.getString("nomemp"));
                                        emp.setApellidopaterno(rs.getString("apepemp"));
                                        emp.setApellidomaterno(rs.getString("apememp"));
                                        emp.setUsuario(rs.getString("usuemp"));
                                        emp.setEstado(rs.getBoolean("estemp"));

                                        rol.setCodigo(rs.getInt("codrol"));
                                        rol.setNombre(rs.getString("nomrol"));
                                        emp.setRol(rol);

                                        lista.add(emp);
                              }

                    } catch (SQLException ex) {
                              System.out.println("ERROR EmpleadoDAOImpl.login(): " + ex.toString());
                    } finally {
                              objconexion.cerrarConexion(xcon);
                    }

                    return lista;
          }

}
