package datos;


import java.sql.*;

public class Conexion {
    //variables de conexion con la base de Conexion 
    
    private static final String URL = "jdbc:mysql://junction.proxy.rlwy.net:40371/railway?useSSL=false&useTimezone=true&serverTimezone=UTC&allowPublickeyRetrieval=true";
    private static final String SQL_USER = "root";
    private static final String SQL_PASSWORD = "HZeAvPEJvMyvwlBaqKQmraUCLDrOCnLf";
    
    
    //metodos para la conexion con la base de datos
    
    //obtiene la conexion con la base de datos
    public static Connection getConetion()throws SQLException{
        return DriverManager.getConnection(URL, SQL_USER, SQL_PASSWORD);
    }
    
    //cierra la conexion de la base de datos
    public static void close(Connection conn) throws SQLException{
        conn.close();
    }
    
    //cierra la preparacion de la sentencia
    public static void close(PreparedStatement stmt) throws SQLException{
        stmt.close();
    }
    
    //cierra los resultados traidos desde la base de datos
    public static void close(ResultSet rs) throws SQLException{
        rs.close();
    }
    
}
