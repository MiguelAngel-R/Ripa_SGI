package Procesos;

import ClasesObjeto.Categoria;
import ClasesObjeto.ProductoCategoria;
import datos.CategoriaDAO;
import datos.ProductoDAO;
import java.util.ArrayList;
import java.util.List;

public class ProcesosProductoCategoria {
    
    public List<ProductoCategoria> listarCategoriaConProductos(){
        ProductoDAO productoDao = new ProductoDAO();
        CategoriaDAO categoriaDao = new CategoriaDAO();
        List<ProductoCategoria> categoriaProductos = new ArrayList<>();
        ProductoCategoria categoriaProducto;
        
        for (Categoria categoria: categoriaDao.listarCategorias()) {
            categoriaProducto = new ProductoCategoria();
            categoriaProducto.setCategoria(categoria);
            categoriaProductos.add(categoriaProducto);
        }
        
        for (ProductoCategoria cp : categoriaProductos) {
            cp.setProducto(productoDao.productosPorCategoria(cp.getCategoria().getIdCategoria()));
        }
        
        return categoriaProductos;       
    }
    
    
    public void guardarProductoCategoria(){
        CategoriaDAO categoriaDao= new CategoriaDAO();
        
//        int idCategoria = categoriaDao.listarCategorias().stream().filter(predicate)
    }


    
}
