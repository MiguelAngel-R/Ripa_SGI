
package Procesos;

import ClasesObjeto.Producto;
import ClasesObjeto.Venta;
import datos.ProductoDAO;
import datos.VentaDAO;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.stream.Collectors;

public class EstadisticasVentas {
    
    
    List<Venta> ventas = new ArrayList<>();
    
    List<List<Venta>> ventasPorAño = new ArrayList<>();
    
    List<Integer> años = new ArrayList<>();
    
    public EstadisticasVentas(){
        this.obtenerVentasDB(); 
        this.OrganizarVentasPorAño();
    }
    
    //metodo que permite obtener todas las ventas de la base de datos
    private void obtenerVentasDB(){
        //se crea una instancia de la clase VentaDAO
        VentaDAO ventaDao = new VentaDAO();
        //se llama el metodo que obtiene las ventas de la base de datos
        ventaDao.listarVentas();
        
        //se obtiene la lista de ventas y se guarda en una nueva lista
        this.ventas = ventaDao.ventas;        
    }
    
    //metodo que permite obtener los años en los que se ha tenido ventas
    public void obtenerListaDeAños(int añoInicial, int añoFinal){
        //se recibe el primer año y el ultimo año y apartir de ahi se genera una lista de todos los años con ventas 
        //que han tenido ventas
        for (int i = añoFinal; i <= añoFinal; i++) {
            this.años.add(i);
        }
    }
    
    //metodo que permite recuperar las ventas de cada año en sublistas
    private void OrganizarVentasPorAño(){
        //se obtiene el año inicial de ventas 
        int[] añoInicial = {this.ventas.get(0).getFech().get(Calendar.YEAR)};        
        //se obtiene el año final de ventas 
        int[] añoFinal = {this.ventas.get(this.ventas.size()-1).getFech().get(Calendar.YEAR)};
        
        //se llama el metodo que obtiene la lista de años con ventas para que genere la lista
        this.obtenerListaDeAños(añoInicial[0], añoFinal[0]);
        
        //se crea un for para iterar todas las ventas de la DB 
        for (Venta vent : ventas) {
            //se crea una condicion que me permita manejar el rango de los años con ventas
            if (añoInicial[0] <= añoFinal[0]) {
                //se cargan las sublistas con las ventas de cada año
                this.ventasPorAño.add(
                    //se genera un stream sobre la lista principal, para hacer un filtrado por medio 
                    //de una funcion lambda que permite hacer una busqueda mas rapida segun la condicion
                    this.ventas.stream().filter(              
                        (venta) -> venta.getFech().get(Calendar.YEAR) == añoInicial[0]
                                     
                    //se genera una coleccion con las ventas que pasan el filtro y se cargan a la lista de ventas por año        
                    ).collect(Collectors.toList())
                );                                
            }
            //se incrementa el año para hacer un filtrado de las ventas del año siguiente 
            añoInicial[0]++;
        }            
    }   
    
    //metodo que permite ver las ventas de cada mes de un año en especifico
    public List<List<Object>> ventasMensuales(int año){
        //se crea una lista tipo Object que permita guardar cualquier tipo de danto dentro de esta
        List<Object> totalMes;
        //se crea una lista que guarda listas de tipo Object
        List<List<Object>> totalPorMes = new ArrayList<>();
        //declaramos una variables que permita contabilizar las ventas de cada mes
        int contadorVentasMes = 0;
        
        //generamos un vector con todos los meses del año
        String[] nombresMeses = {
            "enero", "febrero", "marzo", "abril", "mayo", "junio",
            "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"
        };
        
        //creamos un bucle que permita iterar todas las listas de la lista ventasPorAño
        for (List<Venta> list : this.ventasPorAño) {
            //creamos una condicion que me permita ver si la sublista pertenece al año de entrada
            if (list.get(0).getFech().get(Calendar.YEAR) == año) {
                //creamos un bucle que itere todos los meses del vector meses
                for (int mes = 0; mes < 12; mes++) {
                    //creamos un bucle que itere todas las ventas de la sublista 
                    for (Venta venta : list) {
                        //creamos una condicion que permita revisar si el mes de la venta es igual al de la variable mes
                        if (venta.getFech().get(Calendar.MONTH) == mes) {
                            //contamos el valor de la venta ya que pertenece al mes incial
                            contadorVentasMes += venta.getTotal();
                        }else{
                            //se carga la lista 
                            totalMes = new ArrayList<>();
                            //se cargan los datos obtenidos del mes a la lista
                            totalMes.add(contadorVentasMes);
                            totalMes.add(nombresMeses[list.indexOf(venta) - 1]);
                            //se carga la lista de los datos del mes a la lista de ventas por mes
                            totalPorMes.add(totalMes);
                            //se reinicia el contador para contabilizar las ventas del proximo mes
                            contadorVentasMes = 0;
                            
                            break;
                        }                        
                    }
                }
            }
        }      
        //se retorna la lista del total de las ventas por cada mes de un año
        return totalPorMes;                       
    }     
    
    //metodo que permite tener las ventas totales de cada año 
    public List<List<Object>> ventasPorAño(){
        //se crea una lista tipo Object que permita guardar cualquier tipo de danto dentro de esta
        List<Object> totalAño;
        //se crea una lista que guarda listas de tipo Object
        List<List<Object>> totalPorAño = new ArrayList<>();
        // se crea un contador para contabilizar las ventas de cada año
        int añoTotal = 0;
        //se recorre la lista que contiene la lista de ventas por meses de cada año 
        for (List<Venta> list : this.ventasPorAño) {
            //se recorre cada sublista
            for (Venta venta : list) {
                //se suma el valor total de cada venta de la sublista
                añoTotal += venta.getTotal();
            }
            //se crea el objeto lista
            totalAño = new ArrayList<>();
            //se cargan los datos de cada año a la lista totalAño
            //se carga el total de cada año 
            totalAño.add(añoTotal);
            //se carga año 
            totalAño.add(list.get(0).getFech().get(Calendar.YEAR));
            
            //se carga la lista totalAño a la lista principal de todos los años
            totalPorAño.add(totalAño);
        }
        //se retorna la lista de todos los años
        return totalPorAño;
    }    
    
    //metodo que permite obtener la lista de productos de la DB 
    private List<Producto> obtenerProductos(){
        //se crea una instancia de la clase ProductoDAO
        ProductoDAO productoDao = new ProductoDAO();
        //se retorna la lista de todos los productos
        return productoDao.listarProductos();
    }
    
    //metodo que permite ver las estadisticas de un producto respecto a las ventas de un año en especifico
    public List<List<Object>> estadisticasPorProducto(int año){
        //capturamos la lista de productos de la DB
        List<Producto> productosDB = obtenerProductos();
        //se crea una lista para capturar las ventas del año solicitado
        List<Venta> ventasDelAño = null;
        //se crea una lista tipo Object que permita guardar cualquier tipo de danto dentro de esta
        List<Object> estadisticasProducto;
        //se crea una lista que guarda listas de tipo Object
        List<List<Object>> estadisticasPorProducto = new ArrayList<>();
        //se crea una variable que cuente todos los productos que se vendieron en un año 
        int contadorProductos = 0;
        //se crea una variable que cuenta cuantas veces se vendio un producto
        int contadorProducto = 0;
        //se crea una variable que guarde el total de ventas en un año de un producto
        int totalVentaProducto = 0;
        //se crea una variable que guarde el porcentaje de venta de un producto respecto a todas las ventas del año 
        float porcentaje = 0;
        
        //este for permite capturar la lista ventas de un año en especifico
        for (List<Venta> listaVentas: this.ventasPorAño) {
            
            if (listaVentas.get(0).getFech().get(Calendar.YEAR) == año) {
                ventasDelAño = listaVentas;
                break;
            }
        }
        
        //se verefica que el año si tenga ventas
        if (ventasDelAño != null ) {
            //este for itera las ventas del año que se solicito
            for (Venta venta: ventasDelAño) {
                //este for permite contar la cantidad de productos por venta
                for (Producto productos: venta.getProductos()) {
                    contadorProductos += productos.getStrockProducto();
                }

            }           
            //este for permite iterar la lista de productos recuperada de la DB
            for (Producto producto: productosDB) {
                //este for itera las ventas del año que se solicito
                for (Venta venta: ventasDelAño) {
                    //este for permite iterar los productos de cada venta
                    for (Producto product: venta.getProductos()) {
                        //con la siguiente condicion se veifica que el producto que se esta verificando si se encuentre en la venta
                        if (product.getIdProducto() == producto.getIdProducto()) {
                            //se guarda la cantidad de veces que se vendio el producto
                            contadorProducto += product.getStrockProducto();
                            //se rompe el ciclo para que ya verifique en la siguiente venta
                            break;
                        }
                    }
                }
                //se verifica que el producto si se haya vendido para sacar las estadisticas
                if (contadorProducto != 0 ) {
                    //se obtiene el porcentaje de la cantidad vendida del producto sobre la cantidad total de todos los productos vendidos 
                    porcentaje = (100/contadorProductos)*contadorProducto;
                    //se obtiene el total de ventas del producto en el año
                    totalVentaProducto = contadorProducto * producto.getPrecioProducto();
                    //se crea la instancia de la lista que guardara los datos del producto
                    estadisticasProducto = new ArrayList<>();
                    //se guardan los datos en dicha lista
                    estadisticasProducto.add(porcentaje);
                    estadisticasProducto.add(contadorProducto);
                    estadisticasProducto.add(totalVentaProducto);
                    //se guarda la lista que contiene los datos del producto en la lista de datos de cada producto
                    estadisticasPorProducto.add(estadisticasProducto);
                }
                
            }
        }else{
            //si el año no tiene ventas se mostrara un mensaje
            System.out.println("no hay ventas");
        }
        
        //se retorna la lista de sublistas que contienen los datos de cada producto
        return estadisticasPorProducto;        
    }
}
