package main;

import ClasesObjeto.Usuario;
import datos.UsuarioDAO;
import java.util.ArrayList;
import java.util.List;


public class Ripa_SGI {

    public static void main(String[] args) {
        System.out.println("inicio del proyecto");
        System.out.println("Inicio de proyectio RIPA desde perfil Anderson");
        System.out.println("cambio miguel");
        
                UsuarioDAO usuarioDAO = new UsuarioDAO();
        List<Usuario> usuarios = new ArrayList<>();
        for (Usuario usuario : usuarios) {
            System.out.println("Usuario: " + usuario.getUsuario());
            System.out.println("Contraseña: " + usuario.getContraseña());
            System.out.println("Rol: " + usuario.getRoll());     
        }
    }
}
