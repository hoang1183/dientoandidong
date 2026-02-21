package chatserver;

import java.sql.*;

public class DBConnection {

    private static final String URL =
        "jdbc:sqlserver://DaoMinhSon\\SQLEXPRESS01;"
          + "databaseName=chatserver;"
          + "encrypt=true;"
          + "trustServerCertificate=true;";
    private static final String USER = "sa";      // hoặc user SQL của bạn
    private static final String PASS = "123456";    // mật khẩu SQL Server

    public static Connection getConnection() throws Exception {
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
