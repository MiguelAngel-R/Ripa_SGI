package datos;

import ClasesObjeto.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UsuarioDAO {
    
    
    
    //metodos para el transpaso de los datos de los objetos a la base de datos 
    
    //permite la verificacion de un usuario en la base de datos
    public List<Usuario> verificarUsuario(){
        Usuario usuario;
        List<Usuario> usuarios = new ArrayList<>();
        try {
            Connection conn = Conexion.getConetion();
            PreparedStatement stmt = conn.prepareStatement("select * from usuario;");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {                
                usuario = new Usuario();
                usuario.setUsuario(rs.getString("nombre_usuario"));
                usuario.setContraseña(rs.getString("contraseña"));
                usuario.setRoll(rs.getString("rol"));
                usuarios.add(usuario);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }
        
        
        return usuarios;
    }
}
