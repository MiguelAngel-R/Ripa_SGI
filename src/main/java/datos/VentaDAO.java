
package datos;

import ClasesObjeto.Empleado;
import ClasesObjeto.Producto;
import ClasesObjeto.Venta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;





public class VentaDAO {
    
    public void guardarVenta(Venta venta){
        Connection conn = null;
        PreparedStatement stmt = null;
        
        
        try {
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");                     
            stmt.executeUpdate();          
            
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }            
        }
        guardarProductos(venta.getProductos());
        
    }
    
    private void guardarProductos(List<Producto> productos){
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            for (Producto producto : productos) {
                stmt.setInt(1, producto.getIdProducto());
                stmt.executeUpdate();
            }
        } catch (SQLException ex) {
           ex.printStackTrace(System.out);           
        }finally{
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
    }
    
    
    public void listarVentas(){
        List<Venta> ventas = new ArrayList<>();
        Venta venta = null;
        Empleado vendedor;
        int totalVenta = 0;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            rs = stmt.executeQuery();
            while (rs.next()) {  
                venta = new Venta();
                vendedor = new Empleado();
                venta.setIdVenta(rs.getInt("id_venta"));
                venta.setTotal(rs.getInt("total_venta"));
                venta.setFecha(rs.getDate("fecha"));
                vendedor.setNombre(rs.getString("nombre"));
                venta.setVendedor(vendedor);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
                venta.setProductos(obtenerProductosVenta(venta.getIdVenta()));
                for (Producto producto : venta.getProductos()) {
                    totalVenta += (producto.getPrecioProducto() * producto.getStrockProducto());                    
                }
                venta.setTotal(totalVenta);                
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }           
        }      
        
    }
    
    
    private List<Producto> obtenerProductosVenta(int idVenta){
        List<Producto> productos = new ArrayList<>();
        Producto producto;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            rs = stmt.executeQuery();
            while (rs.next()) {                
                producto = new Producto();
                producto.setNombreProducto(rs.getString("nombre_producto"));
                producto.setStrockProducto(rs.getInt("cantidad"));
                producto.setPrecioProducto(rs.getInt("precio_producto"));
                productos.add(producto);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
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
}
