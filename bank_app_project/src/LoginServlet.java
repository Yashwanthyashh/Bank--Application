package src;
import javax.servlet.*;import javax.servlet.http.*;import java.io.*;import java.sql.*;
public class LoginServlet extends HttpServlet{
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException{
  res.setContentType("text/html");
  PrintWriter out=res.getWriter();
  String user=req.getParameter("username");
  String pass=req.getParameter("password");
  try{
    Connection con=Database.getConnection();
    PreparedStatement ps=con.prepareStatement("select * from users where username=? and password=?");
    ps.setString(1,user); ps.setString(2,pass);
    ResultSet rs=ps.executeQuery();
    if(rs.next()){ out.println("Login Success"); }
    else out.println("Invalid Credentials");
  }catch(Exception e){ out.println(e);}
 }
}