
package datos;

import ClasesObjeto.Mesa;
import java.sql.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;




public class MesaDAO {
    Mesa mesa;
    
    
    //permite listar las mesas
    public List<Mesa> listarEstados(){
        //declaracion de las variables locales
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Mesa> mesas = new ArrayList<>();
        
        try {
            //inicializacion de la conexion
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("select * from mesas;");
            rs = stmt.executeQuery();
            while (rs.next()) {                
                mesa = new Mesa();
                mesa.setIdMesa(rs.getInt("id_mesa"));
                mesa.setEstado(rs.getBoolean("estado_mesa"));
                mesas.add(mesa);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            //cierre de la conexion con la base de datos
            try {
                Conexion.close(rs);
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
        return mesas;
    }
    
    //permite actualizar el estado de una mesa
    public void actualizarEstado(){
        //declaracion de las variables locales
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            //inicializacion de la conexion con la base de datos
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("update mesas set estado_mesa = ? where id_mesa = ?");
            //envio de los argumentos a la base de datos
            stmt.setInt(1, this.mesa.getIdMesa());
            stmt.setInt(2, this.mesa.getIdMesa());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            //cierre de la conexion con la base de datos
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }        
        
    }
    
    
    public void isertarMesa(Mesa mesa){
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("insert into mesas(estado_mesa) values(?);");
            stmt.setBoolean(1, mesa.getEstado());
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
    }
}
