import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Registration extends HttpServlet {
    String url = "jdbc:mysql://localhost:3306/pggoog";
    String user = "root";
    String password = "surya@2004";

    String dpath = "com.mysql.cj.jdbc.Driver";
    Connection con = null;
    PreparedStatement ps = null;
    String SQL = "insert into pgusers values(?,?,?,?,?)";

    public void init() {
        try {
            Class.forName(dpath);
            con = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void service(HttpServletRequest req, HttpServletResponse res) {
        try {
        	ps = con.prepareStatement(SQL);
        	String name = req.getParameter("un");
            String pass = req.getParameter("up");
            String age = req.getParameter("ua");
            String email = req.getParameter("ue");
            String phone = req.getParameter("uphone");

            
            if (name == null || name.isEmpty()) {
                
                return;
            }
      

            
            ps.setString(1, name);
            ps.setString(2, pass);
            ps.setInt(3, Integer.parseInt(age)); // This line is now safe
            ps.setString(4, email);
            ps.setString(5, phone);

            int nora = ps.executeUpdate();
            if (nora == 1) {
                
                res.sendRedirect("/PgGoog/login.html");
            } else {
               
                res.sendRedirect("/PgGoog/RegFail.html");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void destroy() {
        try {
            con.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}