package ClasesObjeto;

import java.util.List;

public class ProductoCategoria {
    
    private List<Producto> productos;
    private Categoria categoria;

    public List<Producto> getProducto() {
        return productos;
    }

    public void setProducto(List<Producto> productos) {
        this.productos = productos;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    
    
}
