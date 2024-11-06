package datos;

import ClasesObjeto.Categoria;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {
    
    
    public List<Categoria> listarCategorias(){
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;              
        Categoria categoria;
        List<Categoria> categorias = new ArrayList<>();
        try {
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("select * from categorias;");
            rs = stmt.executeQuery();
            while (rs.next()) {                
                
                categoria = new Categoria();
                categoria.setIdCategoria(rs.getInt("id_categoria"));
                categoria.setCategoria(rs.getString("nombre"));
                categorias.add(categoria);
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
        
//        for (ProductoCategoria cp : categoriaProductos) {
//            cp.setProducto(productoDao.productosPorCategoria(cp.getCategoria().getIdCategoria()));
//        }        
        return categorias;
    }
    
    
    public void insertarCategoria(Categoria categoria){
        Connection conn = null;
        PreparedStatement stmt = null;
        
        
        try {
            conn = Conexion.getConetion();
            stmt = conn.prepareStatement("insert into categoria(nombre) values(?);");            
            stmt.setString(1, categoria.getCategoria());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }finally{
            try {                
                Conexion.close(stmt);
                Conexion.close(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
        
//        for (ProductoCategoria cp : categoriaProductos) {
//            cp.setProducto(productoDao.productosPorCategoria(cp.getCategoria().getIdCategoria()));
//        }        
        
    }
    
    
    
    
}
