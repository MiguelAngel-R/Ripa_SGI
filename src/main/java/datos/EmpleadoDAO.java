
package datos;

import ClasesObjeto.Empleado;
import java.sql.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class EmpleadoDAO {
    
    
    public List<Empleado> Listar(){
        List<Empleado> empleados = new ArrayList<>();
        Empleado empleado;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        
        try {
            //inicio de la conexion
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("select * from empleados;");
            rs = stmt.executeQuery();
            //se obtienen los datos de la base de datos
            while (rs.next()) {                
                empleado = new Empleado();
                empleado.setCodigo(rs.getInt("cod_empleado"));
                empleado.setCedula(rs.getInt("cedula"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setApellidos(rs.getString("apellido"));
                empleado.setEdad(rs.getInt("edad"));
                empleado.setFechaIngreso(rs.getDate("fecha_ingreso"));
                empleado.setTelefono("");
                empleado.setPuesto(rs.getString("puesto"));
                empleados.add(empleado);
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
        return empleados;
    }
    
    public void insertarEmpleado(Empleado empleado){
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            stmt.setInt(1, empleado.getCodigo());
            stmt.setInt(2, empleado.getCedula());
            stmt.setString(3, empleado.getNombre());
            stmt.setString(4, empleado.getApellidos());
            stmt.setInt(5, empleado.getEdad());
            stmt.setDate(6, empleado.getFechaIngreso());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(EmpleadoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    
    public void actualizarEmpleado(Empleado empleado){
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            stmt.setInt(1, empleado.getCodigo());
            stmt.setInt(2, empleado.getCedula());
            stmt.setString(3, empleado.getNombre());
            stmt.setString(4, empleado.getApellidos());
            stmt.setInt(5, empleado.getEdad());
            stmt.setDate(6, empleado.getFechaIngreso());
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
    
    
    public void eliminarEmpleado(int codigo){
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            stmt.setInt(1, codigo);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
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
