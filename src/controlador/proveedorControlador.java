package controlador;

import bd.Conexion;
import modelo.proveedor;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author Ignacio
 */
public class proveedorControlador {
    
    Conexion con = new Conexion();

   
    public ArrayList<proveedor> listar() {
        ArrayList<proveedor> lista = new ArrayList<>();
        try (Connection cn = con.obtenerConexion()) {
            String sql = "SELECT * FROM proveedor";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                proveedor p = new proveedor(
                        rs.getInt("id_proveedor"),
                        rs.getString("nombre_proveedor"),
                        rs.getString("fono_proveedor"),
                        rs.getString("direccion_proveedor")
                );
                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar proveedores: " + e.getMessage());
        }
        return lista;
    }

    
    public boolean insertar(proveedor p) {
        try (Connection cn = con.obtenerConexion()) {
            String sql = "INSERT INTO proveedor(nombre_proveedor, fono_proveedor, direccion_proveedor) VALUES (?,?,?)";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, p.getNombreProveedor());
            ps.setString(2, p.getFonoProveedor());
            ps.setString(3, p.getDireccionProveedor());
            ps.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al insertar proveedor: " + e.getMessage());
        }
        return false;
    }

  
    public boolean actualizar(proveedor p) {
        try (Connection cn = con.obtenerConexion()) {
            String sql = "UPDATE proveedor SET nombre_proveedor=?, fono_proveedor=?, direccion_proveedor=? WHERE id_proveedor=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, p.getNombreProveedor());
            ps.setString(2, p.getFonoProveedor());
            ps.setString(3, p.getDireccionProveedor());
            ps.setInt(4, p.getIdProveedor());
            ps.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar proveedor: " + e.getMessage());
        }
        return false;
    }

   
    public boolean eliminar(int id) {
        try (Connection cn = con.obtenerConexion()) {
            String sql = "DELETE FROM proveedor WHERE id_proveedor=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar proveedor: " + e.getMessage());
        }
        return false;
    }
}
    