package Procesos;
import ClasesObjeto.Venta;
import datos.VentaDAO;
import java.util.List;


public class ProcesosVenta {
    
    private List<Venta> ventas;
    
    public void ProcesosVenta()
    {
        
    }
    
    public void nuevaVenta(Venta venta)
    {
        ventas.add(venta);
    }
    
    public void guardarVenta(Venta venta)
    {
       VentaDAO ventaDAO = new VentaDAO();
       ventaDAO.guardarVenta(venta);
    }
    
    public void verificarEstados(int idMesa)
    {
        for (Venta venta : ventas) {
            if (true) {
            }

        }
            
    }
    
    public void actualizarVenta(Venta venta, int posicion)
    {
        this.ventas.set(posicion, venta);
        if (verificarEstadoVenta(posicion)) {
            this.guardarVenta(venta);
        }
    }
    
    public boolean verificarEstadoVenta(int posicion)
    {
        
        if (ventas.get(posicion).getEstado().equalsIgnoreCase("pagado")) {
            return true;
        }
        else{
            return false;
        }
    }
    
    
    
    
}
