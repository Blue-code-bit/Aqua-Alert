/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aqua.alert;

/**
 *
 * @author azul_
 */
    import java.sql.*;

public class Example_Query_AquaAlert {
private Connection con;

    public Example_Query_AquaAlert() {
this.con = Conexion.conectar();
    }

    // INSERT
    public void insertarAgricultor(Agricultor a) throws SQLException {
        String sql = "INSERT INTO Farmer VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "AGR-" + a.getNombre()); // genera un ID
        ps.setString(2, a.getNombre());
        ps.setString(3, a.getCultivo());
        ps.setString(4, a.getNombre() + "@aquaalert.com"); // email temporal
        ps.executeUpdate();
        System.out.println("Agricultor guardado");
    }

    // SELECT
    public void listarAgricultores() throws SQLException {
        String sql = "SELECT * FROM Farmer";
        ResultSet rs = con.createStatement().executeQuery(sql);
        while (rs.next()) {
            System.out.println(rs.getString("farmer_id") 
                + " - " + rs.getString("first_name"));
        }
    }
}