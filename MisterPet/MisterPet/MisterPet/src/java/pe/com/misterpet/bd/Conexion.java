package pe.com.misterpet.bd;

import java.sql.*;

public class Conexion {

          private String usuario = "root";
          private String clave = "2828";
          private String cadena = "jdbc:mysql://localhost:3306/MisterPet_BD?useSSL=false&allowPublicKeyRetrieval=true";
          private String driver = "com.mysql.cj.jdbc.Driver";

          public Connection obtenerConexion() {
                    Connection xcon = null;
                    try {
                              Class.forName(driver);
                              xcon = DriverManager.getConnection(cadena, usuario, clave);
                    } catch (ClassNotFoundException | SQLException ex) {
                              System.out.println("Error de conexion: " + ex.toString());
                    }
                    return xcon;
          }

          public void cerrarConexion(Connection xcon) {
                    if (xcon != null) {
                              try {
                                        xcon.close();
                              } catch (SQLException ex) {
                                        System.out.println("Error al cerrar la conexion: " + ex.toString());
                              }
                    }
          }

}
