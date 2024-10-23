
package datos;

import ClasesObjeto.Empleado;
import ClasesObjeto.Producto;
import ClasesObjeto.Venta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;





public class VentaDAO {
    
    //metodo para guardar una venta en la DB
    public void guardarVenta(Venta venta){
        //declaracion de variables
        Connection conn = null;
        PreparedStatement stmt = null;
        
        
        try {
            //inicio de la conexion
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");                     
            
            //se ejecuta el query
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
        //se llama el metodo que guarda los productos de la venta en la DB
        guardarProductos(venta.getProductos());
        
    }
    
    // metodo que me permite guardar los productos de una venta en la DB
    private void guardarProductos(List<Producto> productos){
        //se declaran las variables
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            //inicio de la conexion con la DB
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            //se recorre la lista de productos con para enviarlos a la DB
            for (Producto producto : productos) {
                //se cargan los datos del producto
                stmt.setInt(1, producto.getIdProducto());
                //se ejecuta el query con los datos cargados
                stmt.executeUpdate();
            }
        } catch (SQLException ex) {
           ex.printStackTrace(System.out);           
        }finally{
            //se cierra la conexion la DB
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
    }
    
    //metodo que permite listar las ventas
    public void listarVentas(){
        //declaracion de variables
        List<Venta> ventas = new ArrayList<>();
        Venta venta = null;
        Empleado vendedor;
        int totalVenta = 0;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            //inicio de la conexion con la DB
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            rs = stmt.executeQuery();
            
            //se traen los datos de la DB por medio de un ciclo
            while (rs.next()) {  
                
                //se crean los objetos para la venta y el empleado de la venta
                venta = new Venta();
                vendedor = new Empleado();
                //se cargan los datos de la DB a el objeto de la venta y el empleado
                venta.setIdVenta(rs.getInt("id_venta"));
                venta.setTotal(rs.getInt("total_venta"));
                venta.setFecha(rs.getDate("fecha"));
                vendedor.setNombre(rs.getString("nombre"));
                
                //se carga el objeto de la venta a la lista de ventas
                venta.setVendedor(vendedor);
                ventas.add(venta);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            //se cierra la conexion con la DB
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
                //se recorre la lista de ventas para cargarle a cada venta la lista de productos asociados con esta
                for (Venta item : ventas) {
                    //se recupera la lista de productos asiados y se cargan a la venta
                    item.setProductos(obtenerProductosVenta(item.getIdVenta()));
                    //se recorre la lista de productos para obtener el valor y la cantidad de cada uno
                    for (Producto producto : venta.getProductos()) {
                        //se suman los valores de dichos productos
                        totalVenta += (producto.getPrecioProducto() * producto.getStrockProducto());                    
                    }                    
                    //se carga el valor total de la venta a la venta
                    item.setTotal(totalVenta);                
                }
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }           
        }      
        
    }
    
    //metodo que permite recuperar la lista de productos asociados a una venta
    private List<Producto> obtenerProductosVenta(int idVenta){
        //declaracion de las variables
        List<Producto> productos = new ArrayList<>();
        Producto producto;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            //inicio de la conexion con la DB
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            rs = stmt.executeQuery();
            //se obtienen los datos de la DB con un while
            while (rs.next()) {       
                //se crea el objeto para guardar los datos del producto
                producto = new Producto();
                //se cargan los datos al objeto
                producto.setNombreProducto(rs.getString("nombre_producto"));
                producto.setStrockProducto(rs.getInt("cantidad"));
                producto.setPrecioProducto(rs.getInt("precio_producto"));
                //se guarda el objeto en la lista de productos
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
}
