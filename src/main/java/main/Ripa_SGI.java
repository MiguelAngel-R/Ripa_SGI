package main;

import ClasesObjeto.Empleado;
import ClasesObjeto.Producto;
import ClasesObjeto.Usuario;
import Procesos.ProcesosUsuario;
import datos.EmpleadoDAO;
import datos.ProductoDAO;
import java.awt.TextField;
import java.time.LocalDate;
import javax.swing.JOptionPane;




public class Ripa_SGI {

    public static void main(String[] args) {
        

//        ProductoDAO productoDao = new ProductoDAO();
//        
//        Producto producto = new Producto();
//        
//        for (Producto pr : productoDao.listarProductos()) {
//            System.out.println("Id: " + pr.getIdProducto());
//            System.out.println("Nombre: " + pr.getNombreProducto());  
//            System.out.println("Precio: " + pr.getPrecioProducto());
//            System.out.println("Stock: " + pr.getStrockProducto());
//        }
        
        
//        EmpleadoDAO empleadoDao = new EmpleadoDAO();
//        
//        System.out.println(empleadoDao.verificarEmpleado(1033321));
                  
        String uno = "Uno";
        String dos = "Dos";
        String tres = "Tres";

        String resultado = String.format("%s - %10s", uno, dos);
        System.out.println(resultado);
        
    }                     
}
