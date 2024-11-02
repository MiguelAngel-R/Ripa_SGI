package datos;

import ClasesObjeto.Categoria;
import ClasesObjeto.Producto;
import ClasesObjeto.ProductoCategoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ProductoCategoriaDAO {
    
    
    public List<ProductoCategoria> listarCategoriasConProductos(){
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ProductoDAO productoDao = new ProductoDAO();
        List<ProductoCategoria> categoriaProductos = new ArrayList<>();
        ProductoCategoria categoriaProducto;
        Categoria categoria;
        
        try {
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            rs = stmt.executeQuery();
            while (rs.next()) {                
                categoriaProducto = new ProductoCategoria();
                categoria = new Categoria();
                categoria.setIdCategoria(rs.getInt("id_categoria"));
                categoria.setCategoria(rs.getString("nombre"));
                categoriaProducto.setCategoria(categoria);
                categoriaProductos.add(categoriaProducto);
            }
            
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            try {
                Conexion.close(rs);
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
        
        for (ProductoCategoria cp : categoriaProductos) {
            cp.setProducto(productoDao.productosPorCategoria(cp.getCategoria().getIdCategoria()));
        }        
        return categoriaProductos;
    }
    
    
    public void insertarproductosCategoria(List<Producto> productos){
        Connection conn = null;
        PreparedStatement stmt = null;
        
        
        
        try {
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("");
            
        } catch (SQLException ex) {
            Logger.getLogger(ProductoCategoriaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
    
    
    
    
}
