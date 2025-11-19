package bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


        
/**
 *
 * @author Ignacio
 */
public class Conexion {
    
    public Connection obtenerConexion(){
        
        Connection Conexion = null;
        
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            Conexion = DriverManager.getConnection("jdbc:mysql://localhost:3306/botilleria", "root", "");
            
            System.out.println("Conexion exitosa");
            
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error al conectar : "+ e.getMessage());
        }
        return Conexion;
    }
    
    
}
