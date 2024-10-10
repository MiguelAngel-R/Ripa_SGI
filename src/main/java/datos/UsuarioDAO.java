package datos;

import ClasesObjeto.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class UsuarioDAO {
    
    
    
    //metodos para el transpaso de los datos de los objetos a la base de datos 
    
    //permite la verificacion de un usuario en la base de datos
    public List<Usuario> verificarUsuario(){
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
    public void crearUsuario(Usuario usuario){
        //variables para la conexion
        Connection conn = null;
        PreparedStatement stmt= null;
        
        try {
            //inicializacion de la conexion 
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("insert into usuario(nombre_usuario, contraseña, rol) values (?, ?, ?) ");
            //se cargan los argumentos para enviar a la base de datos
            stmt.setString(1, usuario.getUsuario());
            stmt.setString(2, usuario.getContraseña());
            stmt.setString(0, usuario.getRoll());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            //en este bloque se cierra la conexion con la base de datos
            try {
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace();                
            }
        }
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
    public void eliminarUsuario(Usuario usuario){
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
