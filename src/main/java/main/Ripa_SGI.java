package main;

import ClasesObjeto.Empleado;
import ClasesObjeto.Usuario;
import datos.EmpleadoDAO;
import datos.UsuarioDAO;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Ripa_SGI {

    public static void main(String[] args) {
//        System.out.println("inicio del proyecto");
//        System.out.println("Inicio de proyectio RIPA desde perfil Anderson");
//        System.out.println("cambio miguel");
//        
//        EmpleadoDAO empleadoDao = new EmpleadoDAO();
//        List<Empleado> empleados = empleadoDao.Listar();
//        for (Empleado empleado : empleados) {
//            System.out.println("empleado: " + (empleados.indexOf(empleado) + 1));
//            System.out.println(empleado.getNombre());    
//            System.out.println(empleado.getApellidos());
//        }
        
        LocalDate fechaActual = LocalDate.now();
        Calendar fecha = Calendar.getInstance();
        Date fe = Date.from(fechaActual.atStartOfDay(ZoneId.systemDefault()).toInstant());
        
        int año = fechaActual.getMonthValue() - 1;
        
        System.out.println("fecha actual " + año);
        
    }                     
}
