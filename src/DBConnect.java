import java.sql.*;
import java.util.*;

class DBConnect {
        Scanner sc=new Scanner(System.in);
        String driverName="com.mysql.cj.jdbc.Driver";
        String dbURL="jdbc:mysql://localhost:3306/shoppingdb";
        String dbUser="root";
        String dbPass="";
        static Connection con;
        DBConnect() throws Exception {
            Class.forName(driverName);
            con=DriverManager.getConnection(dbURL,dbUser,dbPass);
        }
}
