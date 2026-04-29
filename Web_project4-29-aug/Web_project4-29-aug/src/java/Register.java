
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.swing.JOptionPane;

public class Register extends HttpServlet
{

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
    try
    {
        res.setContentType("text/html");
        String rollno=req.getParameter("roll");
        String name=req.getParameter("n");
        String per=req.getParameter("per");
    
        PrintWriter pw=res.getWriter();
        /*
        pw.println("<h2>Student Details</h2>");
        pw.println("<pre>");
        pw.println("Roll no="+rollno);
        pw.println("Name="+name);
        pw.println("percent="+per);
    pw.println("</pre>");
*/
   
             
       
       
       
//1. Load the driver class.

Class.forName("com.mysql.cj.jdbc.Driver");

//2.Make the Connection object.

Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/Tushar","root","");

//3.Create PreparedStatement object
PreparedStatement ps=cn.prepareStatement("insert into student(rollno,name,percent) values(?,?,?)");

ps.setString(1,rollno);
ps.setString(2,name);
ps.setString(3,per);

//4. Execute the query

pw.println("done");


boolean b=ps.execute();
if(b==false)
{
//pw.println("Data Insert successfully");

//res.sendRedirect("Fetch");
    RequestDispatcher rd=req.getRequestDispatcher("Fetch");
    rd.forward(req, res);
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