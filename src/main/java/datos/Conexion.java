package datos;


import java.sql.*;

public class Conexion {
    //variables de conexion con la base de Conexion 
    
    private static final String URL = "jdbc:mysql://localhost:3306/test?useSSL=false&useTimezone=true&serverTimezone=UTC&allowPublickeyRetrieval=true&";
    private static final String SQL_USER = "root";
    private static final String SQL_PASSWORD = "1001";
    
    
    //metodos para la conexion con la base de Conexion
    
    public static Connection getConetion()throws SQLException{
        return DriverManager.getConnection(URL, SQL_USER, SQL_PASSWORD);
    }
    
    public static void close(Connection conn) throws SQLException{
        conn.close();
    }
    
    public static void close(PreparedStatement stmt) throws SQLException{
        stmt.close();
    }
    
    public static void close(ResultSet rs) throws SQLException{
        rs.close();
    }
    
}
