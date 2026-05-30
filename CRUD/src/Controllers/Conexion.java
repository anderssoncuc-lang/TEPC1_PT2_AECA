
package Controllers;
// Importar la libreria de sql
import java.sql.*;

public class Conexion {
    //Clase conexión
    //Creacion de conexión
    Connection conn;
    //url, usuario y contrasena
    String url = "jdbc:mysq1://localhost:3307/tienda";
    String user = "root";
    String pass = "1234";

    public Connection Conexion() {
    //try-catch
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection(url, user, pass) ;
        }catch (Exception e) {
        System.out.println("Error: " + e.getMessage ());
}

        return conn;
    }

}
