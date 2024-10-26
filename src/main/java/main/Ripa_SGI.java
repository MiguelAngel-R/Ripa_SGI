package main;

import ClasesObjeto.Empleado;
import ClasesObjeto.Usuario;
import Procesos.ProcesosUsuario;
import datos.EmpleadoDAO;
import java.awt.TextField;
import java.time.LocalDate;




public class Ripa_SGI {

    public static void main(String[] args) {
        
        EmpleadoDAO empleadoDao = new EmpleadoDAO();
//        Empleado empleado = new Empleado();
//        
//        empleado.setCodigo(1010);
//        empleado.setCedula(1515);
//        empleado.setNombre("jhorss");
//        empleado.setApellidos("pollon");
//        empleado.setEdad(19);
//        empleado.setFechaIngreso(LocalDate.now());
//        empleado.setPuesto("cajero");
//        
//        empleadoDao.insertarEmpleado(empleado);
        
        System.out.println(empleadoDao.eliminarEmpleado(1010));

//        Usuario usuario = new Usuario();
//        
//        usuario.setUsuario("MiguelA");
//        usuario.setContraseña("10");
        
        
//        Procesos.ProcesosUsuario procesosUsuario = new ProcesosUsuario();
//        
////        System.out.println(procesosUsuario.verificarUsuario(usuario));
//        
//        
//        TextField nombre = new TextField("yorki");
//        TextField contaseña = new TextField("cacorro");
//        TextField roll = new TextField("cajero");
//        TextField cod_empleado = new TextField("1010");
//        
//        System.out.println(procesosUsuario.crearUsuario(nombre, contaseña, roll, cod_empleado));
//        
        
        
        
    }                     
}
