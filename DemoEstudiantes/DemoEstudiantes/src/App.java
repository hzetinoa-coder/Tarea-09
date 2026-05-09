import java.sql.*;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/demo?useSSL=false&serverTimezone=UTC",
                "root",
                "Hola1234"
            );

            int opcion;
            do {
                System.out.println("\n--- MENU CRUD ---");
                System.out.println("1. Insertar estudiante");
                System.out.println("2. Mostrar estudiantes");
                System.out.println("3. Actualizar estudiante");
                System.out.println("4. Eliminar estudiante");
                System.out.println("5. Salir");
                System.out.print("Elige una opción: ");
                opcion = sc.nextInt();
                sc.nextLine(); // limpiar buffer

                switch (opcion) {
                    case 1: // CREATE
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Carnet: ");
                        int carnet = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Fecha nacimiento (YYYY-MM-DD): ");
                        String fecha = sc.nextLine();

                        PreparedStatement insert = connection.prepareStatement(
                            "INSERT INTO estudiantes (nombre, carnet, fecha_nacimiento) VALUES (?, ?, ?)"
                        );
                        insert.setString(1, nombre);
                        insert.setInt(2, carnet);
                        insert.setString(3, fecha);
                        insert.executeUpdate();
                        System.out.println("Estudiante insertado.");
                        break;

                    case 2: // READ
                        Statement stmt = connection.createStatement();
                        ResultSet rs = stmt.executeQuery("SELECT * FROM estudiantes");
                        while (rs.next()) {
                            System.out.println(rs.getInt("id") + " - " +
                                               rs.getString("nombre") + " - " +
                                               rs.getInt("carnet") + " - " +
                                               rs.getDate("fecha_nacimiento"));
                        }
                        break;

                    case 3: // UPDATE
                        System.out.print("ID del estudiante a actualizar: ");
                        int idUpdate = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Nuevo nombre: ");
                        String nuevoNombre = sc.nextLine();

                        PreparedStatement update = connection.prepareStatement(
                            "UPDATE estudiantes SET nombre=? WHERE id=?"
                        );
                        update.setString(1, nuevoNombre);
                        update.setInt(2, idUpdate);
                        update.executeUpdate();
                        System.out.println("Estudiante actualizado.");
                        break;

                    case 4: // DELETE
                        System.out.print("ID del estudiante a eliminar: ");
                        int idDelete = sc.nextInt();

                        PreparedStatement delete = connection.prepareStatement(
                            "DELETE FROM estudiantes WHERE id=?"
                        );
                        delete.setInt(1, idDelete);
                        delete.executeUpdate();
                        System.out.println("Estudiante eliminado.");
                        break;

                    case 5:
                        System.out.println("Saliendo...");
                        break;

                    default:
                        System.out.println("Opción inválida.");
                }
            } while (opcion != 5);

            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

