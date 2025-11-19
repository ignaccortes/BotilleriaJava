package controlador;

import bd.Conexion;
import modelo.movInventario;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author Ignacio
 */

public class movInventarioControlador {

    Conexion con = new Conexion();

    // Listar todos los movimientos
    public ArrayList<movInventario> listar() {
        ArrayList<movInventario> lista = new ArrayList<>();
        try (Connection cn = con.obtenerConexion()) {
            String sql = "SELECT * FROM movimientoInventario";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                movInventario m = new movInventario(
                    rs.getInt("id_movimiento"),
                    rs.getInt("id_producto"),
                    rs.getInt("cantidad"),
                    rs.getString("tipo"),
                    rs.getDate("fecha")
                );
                lista.add(m);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar movimientos: " + e.getMessage());
        }
        return lista;
    }

    // Insertar movimiento
    public void insertar(movInventario m) {
        try (Connection cn = con.obtenerConexion()) {
            String sql = "INSERT INTO movimientoInventario (id_producto, cantidad, tipo, fecha) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, m.getIdProducto());
            ps.setInt(2, m.getCantidad());
            ps.setString(3, m.getTipo());
            ps.setDate(4, new java.sql.Date(m.getFecha().getTime()));
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al insertar movimiento: " + e.getMessage());
        }
    }
}