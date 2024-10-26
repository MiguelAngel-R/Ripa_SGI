package datos;

import ClasesObjeto.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class UsuarioDAO {
    
    
    
    //metodos para el transpaso de los datos de los objetos a la base de datos 
    
    //permite la verificacion de un usuario en la base de datos
    public List<Usuario> listarUsuarios(){
        //creacion de las variables
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Usuario usuario;
        List<Usuario> usuarios = new ArrayList<>();
        try {
            //inicio de la conexion
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("select * from usuario;");
            rs = stmt.executeQuery();
            //se obtienen los datos de la base de datos
            while (rs.next()) {                     
                usuario = new Usuario();
                usuario.setUsuario(rs.getString("nombre_usuario"));
                usuario.setContraseña(rs.getString("contraseña"));
                usuario.setRoll(rs.getString("rol"));
                usuarios.add(usuario);
            }
        } catch (SQLException ex) {
            
            ex.printStackTrace(System.out);
        }finally{
            //en este bloque se cierra la conexion con la base de datos
            try {
                Conexion.close(rs);
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }            
        return usuarios;
    }
    
    //permite crear nuevos usuarios y guardarlos en la base de datos 
    public String crearUsuario(Usuario usuario, int cod_empleado){
        //variables para la conexion
        Connection conn = null;
        PreparedStatement stmt= null;
        String resultado = "";
        
        try {
            //inicializacion de la conexion 
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("call insertar_usuario(?, ?, ?, ?)");
            //se cargan los argumentos para enviar a la base de datos
            stmt.setString(1, usuario.getUsuario());
            stmt.setString(2, usuario.getContraseña());
            stmt.setString(3, usuario.getRoll());
            stmt.setInt(4, cod_empleado);
            
            stmt.executeUpdate();
            resultado = "se creo el usuario, correctamente";
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
            resultado = "no se pudo crear el usuario";
        }finally{
            //en este bloque se cierra la conexion con la base de datos
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace();                
            }
        }
        return resultado;
    }
    
    
    //permite actualizar un usuario en la base de datos
    public void actualizarUsuario(Usuario usuario){
        //variables para la conexion
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            //inicializacion de la conexion
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("update usuario set nombre_usuario = ? , contraseña = ?, rol = ?");
            //envio de argumentos para enviar a la base datos
            stmt.setString(1, usuario.getUsuario());
            stmt.setString(2, usuario.getContraseña());
            stmt.setString(3, usuario.getRoll());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            //en este bloque se cierra la conexion con la base de datos
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }            
        }
    }
    
    
    //permite eliminar un usuario en la base de datos
    public void eliminarUsuario(Usuario usuario, int cod_empleado){
        //creacion de variables
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            //inicializacion de la conexion
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("delete from usuario where nombre_usuario = ?, contraseña = ?");
            //envio de los argumentos para enviar a la base de datos 
            stmt.setString(1, usuario.getUsuario());
            stmt.setString(2, usuario.getContraseña());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            //en este bloque se cierra la conexion con la base de datos
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
    }    
}
