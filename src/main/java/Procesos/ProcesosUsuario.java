
package Procesos;

import ClasesObjeto.Usuario;
import datos.UsuarioDAO;
import java.awt.TextField;
import java.util.List;


public class ProcesosUsuario {
    
    
    UsuarioDAO usuarioDao;
    
    public ProcesosUsuario(){
        this.usuarioDao = new UsuarioDAO();
    }
    
    
    public String verificarUsuario(Usuario usuario){        
        List<Usuario> usuarios = this.usuarioDao.listarUsuarios();
        String respuesta = "";
        
        for (Usuario user : usuarios) {
            if (usuario.getUsuario().equalsIgnoreCase(user.getUsuario()) && usuario.getContraseña().equalsIgnoreCase(user.getContraseña())) {
                respuesta = user.getRoll();
                break;
            }
        }
        
        if (respuesta.equalsIgnoreCase("")) {
            return "Usuario o contraseña invalidos.";
        }
        return respuesta;
    }


    public String crearUsuario(TextField nombre, TextField contaseña, TextField roll, TextField cod_empleado){
        Usuario usuario = new Usuario();
        
        usuario.setUsuario(nombre.getText());
        usuario.setContraseña(contaseña.getText());
        usuario.setRoll(roll.getText());
        
        return this.usuarioDao.crearUsuario(usuario, Integer.parseInt(cod_empleado.getText()));       
        
    }
    
    public String eliminarUsuario(TextField nombre, TextField contaseña, TextField cod_empleado){
        Usuario usuario = new Usuario();
        
        usuario.setUsuario(nombre.getText());
        usuario.setContraseña(contaseña.getText());
        
        this.usuarioDao.eliminarUsuario(usuario, Integer.parseInt(cod_empleado.getText()));  
        
        return "";
    }   
    
    
}
