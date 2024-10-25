package datos;

import ClasesObjeto.Inventario;
import ClasesObjeto.Lote;
import java.sql.*;
import java.util.*;


public class InventarioDAO {
    
    Inventario inventario;
    
    //metodo para obtener el listado de los insumos del inventario
    public List<Inventario> ListarInventario(){
        //declaracion de las variables locales
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Inventario> listaInventario = new ArrayList<>();
        
        try {
            //inicializacion de la conexion con la base de datos
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            rs = stmt.executeQuery();
            //se Obtiene el inventario de la base de datos y se guarda en una lista
            while (rs.next()) {                
                this.inventario = new Inventario();
                this.inventario.setIdInsumo(rs.getInt("id_inventario"));
                this.inventario.setNombreInsumo(rs.getString("nombre_inv"));
                this.inventario.setMarcaInsumo(rs.getString("nombre"));                
                this.inventario.setPrecioInsumo(rs.getInt("precio_inv"));
                listaInventario.add(inventario);
            }
            
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            //se cierra la conexion con la base de datos
            try {
                Conexion.close(rs);
                Conexion.close(stmt);
                Conexion.close(conn);
                
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        } 
        return listaInventario;
    }   
    
    //metodo para insertar un nuevo insumo a la DB
    public void insertarInsumo(Inventario inventario, String proveedor){
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            //inicializacion de la conexion
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            //se envian los argumentos para la busqueda en la base de datos
            stmt.setString(1, inventario.getNombreInsumo());
            stmt.setInt(2, inventario.getStockInsumo());
            stmt.setInt(3, inventario.getPrecioInsumo());
            stmt.setString(4, proveedor);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            try {
                //se cierra la conexion con la base de datos
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
    }    
    
    private List<Lote> ObtenerCantidadInsumoPorLotes(int idInsumo){
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Lote> lotes = new ArrayList<>();
        Lote lote;
        try {
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            rs = stmt.executeQuery();            
            
            while (rs.next()){  
                lote = new Lote();
                lote.setLote(rs.getInt("lote"));
                lote.setFechaVencimiento(rs.getDate("fecha_vencimiento").toLocalDate());
                lote.setCantidad(rs.getInt(rs.getInt("cantidad")));
                lotes.add(lote);
                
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
        return lotes;
        
    }
    
    //metodo para actualizar insumos en la base de datos
    public void actualizarInventario(Inventario inventario){
        //declaracion de variables
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            //inicializacion de la conexion
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            //se envian los argumentos para la busqueda en la base de datos
            stmt.setString(1, inventario.getNombreInsumo());
            stmt.setInt(2, inventario.getStockInsumo());
            stmt.setInt(3, inventario.getPrecioInsumo());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            try {
                //se cierra la conexion con la base de datos
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
    }
    
    //metodo para eliminar insumos en la base de datos
    public void eliminarInsumo(int idInsumo){
        //declaracion de las variables
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            //inicializacion de la conexion con la base de datos
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            //se envian los argumetos para la busqueda del dato en la base de datos
            stmt.setInt(1, idInsumo);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            try {
                //se cierra la conexion con la base de datos
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }        
    }    
}
