package bank.management.system;
import java.sql.*;
import java.io.*;
import java.util.Properties;

public class Conn {
    Connection c;
    Statement s;

    public Conn() {
        try {
            Properties props = new Properties();
            FileInputStream fis = new FileInputStream("dbconfig.properties");
            props.load(fis);

            String url = props.getProperty("db.url");
            String username = props.getProperty("db.username");
            String password = props.getProperty("db.password");

            c = DriverManager.getConnection(url, username, password);
            s = c.createStatement();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}




