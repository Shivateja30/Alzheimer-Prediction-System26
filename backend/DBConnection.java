package backend;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection connect(){

        Connection con = null;

        try{

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/alzheimer_db",
            "root",
            "password");

        }

        catch(Exception e){
            System.out.println(e);
        }

        return con;
    }

}