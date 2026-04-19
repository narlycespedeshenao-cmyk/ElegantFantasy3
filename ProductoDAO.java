package com.elegantfantasy.dao;

import com.elegantfantasy.conexion.ConexionBD;
import com.elegantfantasy.modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductoDAO {

    Connection conexion;

    public ProductoDAO() {
        conexion = ConexionBD.conectar();
    }

    // INSERTAR
    public void insertarProducto(Producto producto) {

        String sql = "INSERT INTO producto(nombre, precio) VALUES (?, ?)";

        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());

            ps.executeUpdate();

            System.out.println("Producto insertado correctamente");

        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }

    // CONSULTAR
    public void consultarProductos() {

        String sql = "SELECT * FROM producto";

        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " - "
                        + rs.getString("nombre") + " - "
                        + rs.getDouble("precio")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar: " + e.getMessage());
        }
    }

    // ACTUALIZAR
    public void actualizarProducto(Producto producto) {

        String sql = "UPDATE producto SET nombre=?, precio=? WHERE id=?";

        try {
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());
            ps.setInt(3, producto.getId());

            ps.executeUpdate();

            System.out.println("Producto actualizado");

        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    // ELIMINAR
    public void eliminarProducto(int id) {

        String sql = "DELETE FROM producto WHERE id=?";

        try {

            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Producto eliminado");

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}