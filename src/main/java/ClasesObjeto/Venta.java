package ClasesObjeto;
import java.sql.Date;
import java.util.Calendar;
import java.util.List;


public class Venta {
    
    private int idVenta;
    private String estado;
    private List<Producto> productos;
    private int total;
    private Date fecha;
    private Mesa mesa;
    private Empleado vendedor;
    private Calendar fech;

    public Venta(){
        fech.setTime(fecha);
    }
    
    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Mesa getMesa() {
        return mesa;
    }

    public void setMesa(Mesa mesa) {
        this.mesa = mesa;
    }

    public Empleado getVendedor() {
        return vendedor;
    }

    public void setVendedor(Empleado vendedor) {
        this.vendedor = vendedor;
    }

    public Calendar getFech() {
        return fech;
    }   
    
}
