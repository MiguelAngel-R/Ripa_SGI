package datos;

import ClasesObjeto.Inventario;
import java.sql.*;
import java.util.*;

public class InventarioDAO {
    
    Inventario inventario;
    
    
    public void ListarInventario(){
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
                this.inventario.setStockInsumo(rs.getInt("stock_inv"));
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
    }
    
}
