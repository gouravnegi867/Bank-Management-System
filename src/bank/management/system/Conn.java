package bank.management.system;
import java.sql.*;

public class Conn {
    Connection c;

    Statement s;

    public Conn() {
        try{
             /*stablish connection*/
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/banksystem","root","2005");
            s  = c.createStatement();   //query execute
        }catch (Exception e){
            e.printStackTrace();
        }


    }
}



