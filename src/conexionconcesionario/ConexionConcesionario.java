/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conexionconcesionario;

/**
 *
 * @author Jean
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet; 
import java.sql.SQLException;
import java.sql.Statement; 

public class ConexionConcesionario {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/concesionario_web"; 
        String usuario = "root"; 
        String contrasena = ""; 

        System.out.println("Conectando a la base de datos...");

        try (Connection conectar = DriverManager.getConnection(url, usuario, contrasena)) {
            
            if (conectar != null) {
                System.out.println("¡Conexión Exitosa!\n");
                System.out.println("=================================================================");
                System.out.println("                      LISTA DE VEHÍCULOS                         ");
                System.out.println("=================================================================");

                // 1. Crear el objeto para enviar la consulta
                Statement sentencia = conectar.createStatement();
                
                // 2. Consulta SQL para traer todos los datos de la tabla 'vehiculo'
                String sql = "SELECT * FROM vehiculo";
                ResultSet resultado = sentencia.executeQuery(sql);

                // 3. Recorrer la tabla de resultados fila por fila
                while (resultado.next()) {
                    // Usamos exactamente los nombres que me pasaste
                    int id = resultado.getInt("id_vehiculo");
                    String marca = resultado.getString("marca");
                    String modelo = resultado.getString("modelo");
                    int anio = resultado.getInt("anio");
                    double precio = resultado.getDouble("precio");

                    // Imprimimos los datos de forma ordenada en la consola
                    System.out.printf("ID: %d | %s %s (%d) | Precio: $%.2f %n", id, marca, modelo, anio, precio);
                }
                System.out.println("=================================================================");
            }

        } catch (SQLException e) {
            System.out.println("Error al intentar consultar los datos.");
            e.printStackTrace();
        }
    }
}
