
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

public class Edit extends HttpServlet
{

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
       
        try
    {
        String name="",per="";
        String roll=req.getParameter("rolll");
        
        //out.println("Hello edit="+roll);
       
        
        
   
        
//1. Load the driver class.

Class.forName("com.mysql.cj.jdbc.Driver");

//2.Make the Connection object.

Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/Tushar","root","");

//3.Create PreparedStatement object
PreparedStatement ps=cn.prepareStatement("select * from student where rollno=?");
ps.setString(1, roll);

//4. Execute the query


ResultSet rs=ps.executeQuery();
while(rs.next())
{
     name=rs.getString(2);
     per=rs.getString(3);
    //out.println(roll+":"+name+":"+per);
}

//5.Close the connection

cn.close();

out.println("<h2>Student Edit</h2>");
out.println("<form action='Update'>");
            out.println("<pre>");
out.println("<input type='text' name='roll' value='"+roll+"' readonly>");
out.println("<input type='text' name='n' value='"+name+"'>");
out.println("<input type='text' name='per' value='"+per+"'>");
       out.println("      <input type='submit' value='Update'>");
            out.println("</pre>");     
        out.println("</form>");


          }
          catch(Exception e)
          {
              System.out.println(e.toString());
          }
    }
}