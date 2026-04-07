package kiemtra_ss14.utility;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.*;

public class DBUtility {
    private static final Dotenv dotenv = Dotenv.load();
    private static final String DB = "my_sql1";

    public static Connection createConnection(){
        try {
            Class.forName(dotenv.get("DRIVER"));

            String url = dotenv.get("CONN_URL")+"/" + DB;
            String user = dotenv.get("USER_NAME");
            String pass = dotenv.get("PASSWORD");


            if (user == null || pass == null) {
                throw new IllegalStateException("Missing DB config in .env file");
            }
            Connection connection = DriverManager.getConnection(url, user, pass);

            System.out.println("Ket noi thanh cong");
            return connection;
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static void closeConnection(Connection connection, Statement statement, ResultSet resultSet){
        if (connection != null){
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        if(statement != null){
            try {
                statement.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        if(resultSet != null){
            try {
                resultSet.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
