
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Update extends HttpServlet
{

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
   
        PrintWriter out=resp.getWriter();
        
            try
    {
        String roll=req.getParameter("roll");
        String name=req.getParameter("n");
        String per=req.getParameter("per");
    
     //out.println("Roll="+roll);
     //out.println("Name="+name);
     //out.println("Percent="+per);
        
     //1. Load the driver class.

Class.forName("com.mysql.cj.jdbc.Driver");

//2.Make the Connection object.

Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/Tushar","root","");

//3.Create PreparedStatement object
PreparedStatement ps=cn.prepareStatement("update student set name=?,percent=? where rollno=?");

ps.setString(1,name);
ps.setString(2,per);
ps.setString(3,roll);

//4. Execute the query


boolean b=ps.execute();
if(b==false)
{
//out.println("Data update successfully");

resp.sendRedirect("Fetch");
}

//5.Close the connection

cn.close();

          }
          catch(Exception e)
          {
              out.println(e.toString());
          }
    
    
    }
    
}