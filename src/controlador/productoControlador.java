package controlador;

import bd.Conexion;
import modelo.producto;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author Ignacio
 */
public class productoControlador {
    
    Conexion con = new Conexion();
    
    
    
    
    public ArrayList<producto> listar(){
        ArrayList<producto> lista = new ArrayList<>();
        
        try (Connection cn = con.obtenerConexion()){
            
            String sql = "SELECT * FROM producto";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()){
                producto p = new producto(
                    rs.getInt("stock"),
                    rs.getString("nombre_producto"),
                    rs.getInt("precio"),
                    rs.getInt("id_producto"),
                    rs.getInt("id_categoria"),
                    rs.getInt("id_proveedor")
                );
                lista.add(p);
            }
      
        } catch (SQLException e) {
            System.out.println("Error al listar producto: "+ e.getMessage());
        }
        
        return lista;
    }
    
    
    
    
    public boolean insertar(producto p){
        try (Connection cn = con.obtenerConexion()){
            
            String sql = "INSERT INTO producto (nombre_producto, precio_producto, stock_producto, id_categoria, id_proveedor) VALUES (?,?,?,?,?)";
            PreparedStatement ps = cn.prepareStatement(sql);
            
            ps.setString(1, p.getNombreProducto());
            ps.setInt(2, p.getPrecioProducto());
            ps.setInt(3, p.getStockProducto());
            ps.setInt(4, p.getIdCategoria());
            ps.setInt(5, p.getIdProveedor());
            
            ps.executeUpdate();
            return true;
            
        } catch (SQLException e){
            System.out.println("Error al insertar producto: " + e.getMessage());
            return false;
        }
    }
    
    
  
   
    public boolean actualizar(producto p){
        try (Connection cn = con.obtenerConexion()){
            
            String sql = "UPDATE producto SET nombre_producto=?, precio_producto=?, stock_producto=?, id_categoria=?, id_proveedor=? WHERE id_producto=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            
            ps.setString(1, p.getNombreProducto());
            ps.setInt(2, p.getPrecioProducto());
            ps.setInt(3, p.getStockProducto());
            ps.setInt(4, p.getIdCategoria());
            ps.setInt(5, p.getIdProveedor());
            ps.setInt(6, p.getIdProducto());
            
            ps.executeUpdate();
            return true;
            
        } catch (SQLException e){
            System.out.println("Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }
    
    
 
    
    public boolean eliminar(int id){
        try (Connection cn = con.obtenerConexion()){
            
            String sql = "DELETE FROM producto WHERE id_producto=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            
            ps.setInt(1, id);
            ps.executeUpdate();
            
            return true;
            
        } catch (SQLException e){
            System.out.println("Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }
    
    
  
    
    public producto obtenerPorId(int id){
        try (Connection cn = con.obtenerConexion()){
            
            String sql = "SELECT * FROM producto WHERE id_producto=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()){
                return new producto(
                    rs.getInt("stock"),
                    rs.getString("nombre_producto"),
                    rs.getInt("precio_producto"),
                    rs.getInt("id_producto"),
                    rs.getInt("id_categoria"),
                    rs.getInt("id_proveedor")
                );
            }
            
        } catch (SQLException e){
            System.out.println("Error al obtener producto: " + e.getMessage());
        }
        return null;
    }
}