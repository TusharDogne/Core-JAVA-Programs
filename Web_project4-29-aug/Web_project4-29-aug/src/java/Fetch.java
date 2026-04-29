
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class Fetch extends HttpServlet
{

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
    try
    {
        res.setContentType("text/html");
        
        PrintWriter pw=res.getWriter();
        
   
        
//1. Load the driver class.

Class.forName("com.mysql.cj.jdbc.Driver");

//2.Make the Connection object.

Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/Tushar","root","");

//3.Create PreparedStatement object
PreparedStatement ps=cn.prepareStatement("select * from student");


//4. Execute the query


ResultSet rs=ps.executeQuery();
pw.println("<table border='2' align='center'>");
pw.println("<caption><h2 bgcolor=`red`>Student Detail</h2></caption>");
pw.println("<tr><th>Roll no</th><th>Name</th><th>Percentage</th><th>Edit</th><th>Delete</th></tr>");
while(rs.next())
{
    String roll=rs.getString(1);
    String name=rs.getString(2);
    String per=rs.getString(3);
    pw.println("<tr><td>"+roll+"</td><td>"+name+"</td><td>"+per+"</td><td><a href='Edit?rolll="+roll+"'>Edittt</a></td><td><a href='Delete'><img src='image/delete.png' width='50px'height='50px'></a></td></tr>");
}
pw.println("</table>");
//5.Close the connection

cn.close();

          }
          catch(Exception e)
          {
              System.out.println(e.toString());
          }     
        
    }
  
}