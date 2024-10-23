package Procesos;
import ClasesObjeto.Venta;
import datos.VentaDAO;
import java.util.List;


public class ProcesosVenta {
    
    private List<Venta> ventas;
    
    public void ProcesosVenta(){
        
    }
    
    //guarda una nueva venta en la lista de ventas
    public void nuevaVenta(Venta venta){
        ventas.add(venta);
    }
    
    //guarda una venta en la base de datos
    public void guardarVenta(Venta venta){
       //se crea un objeto de la clase VentaDAO
       VentaDAO ventaDAO = new VentaDAO();
       //se guarda una venta
       ventaDAO.guardarVenta(venta);
    }
    
//    //verifica el estado de la venta
//    public void verificarEstados(int idMesa){
//        for (Venta venta : ventas) {
//            if (true) {
//            }
//
//        }
//            
//    }
    
    //actualiza una venta ya generada
    public void actualizarVenta(Venta venta, int posicion){
        //cambia el objeto ya guardado con el nuevo objeto actualizado
        this.ventas.set(posicion, venta);
        //se verifica si la venta ya esta paga
        if (verificarEstadoVenta(posicion)) {
            //se guarda la venta por medio del metodo guardarVenta
            this.guardarVenta(venta);
        }
    }
    
    //metodo que permite verificar si una venta ya esta paga
    public boolean verificarEstadoVenta(int posicion){
        
        //se verifica el estado de la venta y se envia una respuesta
        if (ventas.get(posicion).getEstado().equalsIgnoreCase("pagado")) {
            return true;
        }
        else{
            return false;
        }
    }
    
    
    
    
}
