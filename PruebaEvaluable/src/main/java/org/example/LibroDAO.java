package org.example;

import conexion.ConexionBD;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.Optional;
import java.util.Scanner;

public class LibroDAO {


    public void listarLibros() {
        try (Connection con = ConexionBD.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM libro")) {

            while (rs.next()) {
                System.out.printf("ID_Libro: %d - Nombre: %s\n",
                        rs.getInt("id_libro"),
                        rs.getString("nombre"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConexionBD.cerrar();
        }
    }



    public void insertarLibro() {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Nombre del Libro: ");
        String nombre = entrada.nextLine();

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement("INSERT INTO libro (nombre) VALUES (?)")) {

            ps.setString(1, nombre);
            ps.executeUpdate();
            System.out.println("Libro insertado: " + nombre);
        } catch (Exception e) { e.printStackTrace(); }
        finally { ConexionBD.cerrar(); }
    }


    public void listarClientes() {
        try (Connection con = ConexionBD.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM cliente")) {

            while (rs.next()) {
                System.out.printf("ID_Cliente: %d - Nombre: %s - Edad: %d\n",
                        rs.getInt("id_cliente"),
                        rs.getString("nombre"),
                        rs.getInt("edad"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConexionBD.cerrar();
        }
    }


    public void listarVentas() {
        try (Connection con = ConexionBD.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM venta")) {

            while (rs.next()) {
                System.out.printf("ID_Cliente: %d - DetallePedido: %s\n",
                        rs.getInt("id_venta"),
                        rs.getString("detallePedido"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConexionBD.cerrar();
        }
    }

    public void actualizarLibro(int id, String nombre) {
        Scanner entrada = new Scanner(System.in);
        try (Connection con = ConexionBD.getConexion()) {
            String sql = "UPDATE libro SET nombre = ? WHERE id_libro = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setInt(2, id);
            int ejecucion = ps.executeUpdate();
            if (ejecucion > 0) {
                System.out.println("Nombre actualizado para el proyecto ID: " + id);
            } else {
                System.out.println("Nombre no encontrado");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void elimiarLibroporId(int id){
        try (Connection con = ConexionBD.getConexion()){
            String sql = "DELETE FROM libro WHERE id_libro = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,id);
            int ejecucion = ps.executeUpdate();
            if (ejecucion > 0){
                System.out.println("Libro eliminado ID: " + id);
            } else {
                System.out.println("Libro no encontrado");
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }


    public void menu() {
        Scanner entrada = new Scanner(System.in);
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n---- Menú ----");
            System.out.println("1. Mostrar Libro");
            System.out.println("2. Insertar Libro");
            System.out.println("3. Modificar Libro");
            System.out.println("4. Eliminar Libro");
            System.out.println("5. Mostrar Cliente");
            System.out.println("6. Mostrar Ventas");
            System.out.println("0. Salir");
            System.out.print("Elige opción: ");
            if (entrada.hasNextInt()) {
                opcion = entrada.nextInt();
                entrada.nextLine();
            } else {
                System.out.println("Introduce un número válido.");
                entrada.nextLine();
                continue;
            }
            switch (opcion) {
                case 1:
                    System.out.println("Listado Libros");
                    listarLibros();
                    break;
                case 2:
                    insertarLibro();
                    break;
                case 3:
                    System.out.print("ID del Libro a modificar: ");
                    int idActualizar;
                    if (entrada.hasNextInt()) {
                        idActualizar = entrada.nextInt();
                        entrada.nextLine();
                    } else {
                        System.out.println("Introduce un ID válido.");
                        entrada.nextLine();
                        break;
                    }
                    System.out.print("Nuevo Nombre del Libro: ");
                    String nuevoNombre;
                    if (entrada.hasNextLine()) {
                        nuevoNombre = entrada.nextLine();
                        entrada.nextLine();
                        actualizarLibro(idActualizar, nuevoNombre);
                    } else {
                        System.out.println("Introduce un Nombre válido.");
                        entrada.nextLine();
                    }
                    break;
                case 4:
                    System.out.print("ID del Libro a eliminar: ");
                    int idEliminar;
                    if (entrada.hasNextInt()) {
                        idEliminar = entrada.nextInt();
                        entrada.nextLine();
                        elimiarLibroporId(idEliminar);
                    } else {
                        System.out.println("Introduce un ID válido.");
                        entrada.nextLine();
                    }
                    break;
                case 5:
                    System.out.println("Listado Clientes");
                    listarClientes();
                    break;
                case 6:
                    System.out.println("Listado Ventas");
                    listarVentas();
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        entrada.close();
    }
}
