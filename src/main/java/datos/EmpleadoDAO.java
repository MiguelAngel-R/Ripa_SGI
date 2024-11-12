
package datos;

import ClasesObjeto.Empleado;
import java.sql.*;
import java.util.*;
import java.sql.Date;
import java.time.LocalDate;
import javax.swing.JOptionPane;

public class EmpleadoDAO {
    
    //metodo que permite listar todos los empleados 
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
                empleado.setFechaIngreso(rs.getDate("fecha_ingreso").toLocalDate());
                empleado.setTelefono("");
                empleado.setPuesto(rs.getString("puesto"));
                empleados.add(empleado);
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
        return empleados;
    }
    
    //permite ingresar un nuevo empleado a la base de datos
    public void insertarEmpleado(Empleado empleado){
        // declaracion de variables
        Connection conn = null;
        PreparedStatement stmt = null;
        
        
        
        try {
            //inicio de la conexion 
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("call insertar_empleado(?, ?, ?, ?, ?, ?, ?, ?);");
            
            //se cargan los datos a enviar
            stmt.setInt(1, empleado.getCodigo());
            stmt.setInt(2, empleado.getCedula());
            stmt.setString(3, empleado.getNombre());
            stmt.setString(4, empleado.getApellidos());
            stmt.setInt(5, empleado.getEdad());            
            stmt.setDate(6, Date.valueOf(empleado.getFechaIngreso()));
            stmt.setString(7, empleado.getPuesto());
            stmt.setString(8, empleado.getTelefono());
            //se ejecuta el query con los datos cargados
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Empleado ingresado exitosamente");
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }
        finally{
            //cierra la conexion con la base de datos
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
    }

    
    //permite actualizar los datos de un empleado
    public void actualizarEmpleado(Empleado empleado){
        //declaracion de las variables
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            //incio de la conexion
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("call actualizar_empleado(?, ?, ?, ?, ?, ?, ?, ?);");
            
            //se cargan los datos a enviar
            stmt.setInt(1, empleado.getCodigo());
            stmt.setInt(2, empleado.getCedula());
            stmt.setString(3, empleado.getNombre());
            stmt.setString(4, empleado.getApellidos());
            stmt.setInt(5, empleado.getEdad());
            stmt.setDate(6, Date.valueOf(empleado.getFechaIngreso()));
            stmt.setString(7, empleado.getPuesto());
            stmt.setString(8, empleado.getTelefono());
            
            //se ejecuta el query con los datos cargados
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Empleado actualizado exitosamente");
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            //se cierra la conexion
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
    }
    
    
    //permite eliminar un empleado de la base de datos
    public String eliminarEmpleado(int codigo){
        //declaracion de las variables
        Connection conn = null;
        PreparedStatement stmt = null;
        String resultado = "";
        try {
            //inicio de la conexion
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("call eliminar_empleado(?);");
            
            //se cargan los datos a enviar
            stmt.setInt(1, codigo);
            
            //se ejecuta el query con los datos cargados
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Empleado eliminado exitosamente");
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
            System.out.println("no se pudo eliminar el error");
        }finally{
            //se cierra la conexion con la DB
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
                
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
        
        return resultado;
    }
    
    public boolean verificarEmpleado(int codEmpleado){
         //declaracion de las variables
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        String resultado = "";
        boolean bandera = false;
        try {
            //inicio de la conexion
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("select verificar_empleado(?);");
            
            //se cargan los datos a enviar
            stmt.setInt(1, codEmpleado);
            //se ejecuta el query con los datos cargados
            rs = stmt.executeQuery();
            
            while (rs.next()) {                
                if (rs.getInt(1) == 1) {
                    bandera = true;
                    break;
                }
            }            
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("no se pudo eliminar el error");
        }finally{
            //se cierra la conexion con la DB
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
                
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
        return bandera;
    }
    
    
}
