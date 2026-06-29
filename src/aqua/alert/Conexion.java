/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aqua.alert;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author azul_
 */
public class Conexion {
private static final String URL=
            "jdbc:mysql://localhost:3306/aqua_alert";
    private static final String USUARIO ="root";
    private static final String CONTRASENA = "bolillo";
            
    public static Connection conectar(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection conexion = DriverManager.getConnection(
            URL,
            USUARIO,
            CONTRASENA
                    );
        System.out.println("Conexión exitosa MySql :D");
        return conexion;
        }
        catch(SQLException error){
        System.out.println("Error al onectar MySql D:");
        System.out.println(error.getMessage());
        return null;
        }
         catch(ClassNotFoundException e){
        System.out.println("Driver no encontrado: " + e.getMessage());
        return null;
}
    }
}    

