package dao;

/**
 *
 * @author ymart
 */

import db.Conexion;
import model.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class ProductoDao {
    
    //INSERCION DE DATOS
    public void insertar(Producto producto){
        String sql = "INSERT INTO productos (nombre, descripcion, precio, stock, categoria_id, activo) "
                + "VALUES (?,?,?,?,?,?)";
        
        try (Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, producto.getNombre());
            stmt.setString(2, producto.getDescripcion());
            stmt.setDouble(3, producto.getPrecio());
            stmt.setInt(4, producto.getStock());
            stmt.setInt(5, producto.getCategoriaId());
            stmt.setBoolean(6, producto.isActivo());
            
            stmt.executeUpdate();
            System.out.println("Producto insertado correctamente");
        }
        catch (SQLException ex) {
            System.out.println("Error al insertar " + ex.getMessage());
        }
    }
    
    //LISTAR DATOS
    public List<Producto> listar() throws SQLException{
        
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM Productos WHERE activo= true";
        
        try(Connection conn = Conexion.getConexion();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery() ){
            
            while(rs.next()){
                Producto p = new Producto();
                
                p.setId(rs.getInt("Id"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));
                p.setCategoriaId(rs.getInt("categoria_id"));
                p.setActivo(rs.getBoolean("activo"));
                
                lista.add(p);
            }
        }
        catch(SQLException e){
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }
    
    public void actualizar(Producto producto){
        String sql = "UPDATE productos SET nombre=?, descripcion=?, "
                + "precio=?, stock=?, categoria_id=?, activo=? WHERE id=?";
        
        try(Connection conn = Conexion.getConexion();
               PreparedStatement stmt = conn.prepareStatement(sql) ){
            
            stmt.setString(1, producto.getNombre());
            stmt.setString(2, producto.getDescripcion());
            stmt.setDouble(3, producto.getPrecio());
            stmt.setInt(4, producto.getStock());
            stmt.setInt(5, producto.getCategoriaId());
            stmt.setBoolean(6, producto.isActivo());
            stmt.setInt(7, producto.getId());
            
            stmt.executeUpdate();
            System.out.println("Producto actualizado");
        }
        
        catch(SQLException e){
            System.out.println("Error al actualizar: " + e.getMessage());
            
        }
    }
    
   public void inhabilitar(int id){
       String sql = "UPDATE productos SET activo = false WHERE id = ?";
       try(Connection conn = Conexion.getConexion();
               PreparedStatement stmt = conn.prepareStatement(sql)){
           
           stmt.setInt(1, id);
           stmt.executeUpdate();
           System.out.println("Producto inhabilitado");
       }
       catch(SQLException e){
           System.out.println("Error al inhabilitar el producto: " + e.getMessage());
       }
   } 
}
