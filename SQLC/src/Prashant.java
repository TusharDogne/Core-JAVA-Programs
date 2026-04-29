

    import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
public class Prashant {

    public static void main(String[] args) {
       
//1. Load the driver class.

Class.forName("com.mysql.cj.jdbc.Driver");

//2.Make the Connection object.

Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/prashant1","root","");

//3.Create Statement object
PreparedStatem smt=cn.createStatement();

//4. Execute the query


int i=smt.executeUpdate("")");

if(i>0)
{
    System.out.println("Data insert");
}

//5.Close the connection

cn.close();

          }
          catch(Exception e)
          {
              System.out.println(e.toString());
          }
       
       
       
       
    }
   
}
    
