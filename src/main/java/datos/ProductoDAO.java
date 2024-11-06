package datos;

import ClasesObjeto.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ProductoDAO {
    
    //metodo que permite listar los productos de la DB
    public List<Producto> listarProductos(){
        //declaracion de variables
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Producto producto;
        List<Producto> productos = new ArrayList<>();
        
        try {
            //se inicializa la conexion con la DB
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("select * from producto;");
            rs = stmt.executeQuery();
            //se iteran los datos de la DB con un ciclo
            while (rs.next()) {                
                //se crea un objeto para guardar los datos de cada producto de la DB
                producto = new Producto();
                //se guardan los datos en el objeto producto
                producto.setIdProducto(rs.getInt("id_producto"));
                producto.setNombreProducto(rs.getString("nombre_producto"));
                producto.setPrecioProducto(rs.getInt("precio_producto"));
                producto.setStrockProducto(rs.getInt("stock_producto"));
                //se guarda el producto recuperado de la DB en la lista de productos
                productos.add(producto);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            //se cierra la conexion con la DB
            try {
                Conexion.close(rs);
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
        
        return productos;
        
    }
    
    //metodo que permite insertar nuevos productos en da DB
    public void insertarProducto(Producto producto){
        //declaracion de variables
        Connection conn = null;
        PreparedStatement stmt = null;
        
        
        try {
            //se inicializa la conexion con la DB
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("call insertar_producto(?, ?, ?);");
            //se cargan los datos a enviar a la DB en el query
            stmt.setString(1, producto.getNombreProducto());
            stmt.setInt(2, producto.getPrecioProducto());
            stmt.setInt(3, producto.getStrockProducto());
            //se ejecuta el query con los datos cargados previamente
            stmt.executeUpdate();           
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            //se cierra la conexion con la DB
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }        
    }
    
    
    //metodo que permite actualizar un producto de la DB
    public void actualizarProducto(Producto producto){
        //declaracion de variables
        Connection conn = null;
        PreparedStatement stmt = null;
        try {
            //se inicializa la conexion con la DB
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("call actualizar_producto(?, ?, ?, ?);");
            
            //se cargan los datos al query
            stmt.setInt(1, producto.getIdProducto());
            stmt.setString(2, producto.getNombreProducto());
            stmt.setInt(3, producto.getPrecioProducto());
            stmt.setInt(4, producto.getStrockProducto());
            //se ejecuta el query con los datos previamente cargados
            stmt.executeUpdate();           
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            //se cierra la conexion con la DB
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }        
    }
    
    //metodo que permite eliminar un producto de la DB
    public void eliminarProducto(int id){
        //se declaran las variables
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            //se inicializa la conexion con la DB
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("call eliminar_producto(?);");    
            //se cargan los datos al query
            stmt.setInt(1, id);           
            //se ejecuta el query con los datos previamente cargados
            stmt.executeUpdate();           
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            //se cierra la conexion con la DB
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }        
    }
    
    
    public List<Producto> productosPorCategoria(int idCategoria){
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Producto producto;        
        List<Producto> productos = new ArrayList<>();
        
        try {
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("call obtener_productos_categoria(?);");
            stmt.setInt(1, idCategoria);
            rs = stmt.executeQuery();
            
            while (rs.next()) {                
                producto = new Producto();
                producto.setIdProducto(rs.getInt("id_producto"));
                producto.setNombreProducto(rs.getString("nombre_producto"));
                producto.setPrecioProducto(rs.getShort("precio_producto"));
                producto.setStrockProducto(rs.getInt("stock_producto"));
                productos.add(producto);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            //se cierra la conexion con la DB
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }      
        return productos;   
    }    
    
}
