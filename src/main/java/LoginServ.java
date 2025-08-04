

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class LoginServ
 */
@WebServlet("/LoginServ")
public class LoginServ extends HttpServlet {
	String url = "jdbc:mysql://localhost:3306/pggoog";
	String user = "root";
	String password = "surya@2004";

	String dpath = "com.mysql.cj.jdbc.Driver";
	Connection con = null;
	PreparedStatement ps = null;
	ResultSet rs = null;
	String SQL = "SELECT * FROM pgusers WHERE username=? and password=?";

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
			ps.setString(1, name);
			ps.setString(2, pass);

			rs=ps.executeQuery();

			if(rs.next()) {
				res.sendRedirect("/PgGoog/home.html");
			} else {
				res.sendRedirect("/PgGoog/loginFail.html");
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
