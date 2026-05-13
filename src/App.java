import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("\n\n------ DEMO: CONECTANDO A LA BASE DE DATOS ------");

  try {

            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/demo",
                    "root",
                    "Escobar$2006");

            System.out.println("Conexión exitosa");



            // INSERT
            PreparedStatement insertStatement = connection.prepareStatement(
                    "INSERT INTO estudiantes (nombre,carnet, fecha_nacimiento) VALUES (?,?,?)");

            insertStatement.setString(1, "Juan Carlos");
            insertStatement.setString(2, "7690262");
            insertStatement.setString(3, "2001-01-25");

            insertStatement.executeUpdate();

            System.out.println("Datos insertados");



            // UPDATE
            PreparedStatement updateStatement = connection.prepareStatement(
                    "UPDATE estudiantes SET nombre=? WHERE carnet=?");

            updateStatement.setString(1, "Miguel");
            updateStatement.setString(2, "7690262");

            updateStatement.executeUpdate();

            System.out.println("Datos actualizados");



            // SELECT
            PreparedStatement selectStatement = connection.prepareStatement(
                    "SELECT * FROM estudiantes");

            ResultSet resultSet = selectStatement.executeQuery();

            while (resultSet.next()) {

                String nombre = resultSet.getString("nombre");
                String carnet = resultSet.getString("carnet");
                String fecha = resultSet.getString("fecha_nacimiento");

                System.out.println(nombre + " " + carnet + " " + fecha);
            }



            // DELETE
            PreparedStatement deleteStatement = connection.prepareStatement(
                    "DELETE FROM estudiantes WHERE carnet=?");

            deleteStatement.setString(1, "7690262");

            deleteStatement.executeUpdate();

            System.out.println("Registro eliminado");

            connection.close();

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}      