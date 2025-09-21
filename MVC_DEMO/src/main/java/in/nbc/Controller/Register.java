package in.nbc.Controller;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.RequestDispatcher;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.nbc.DBCon.dbConnection;

@WebServlet("/registeruser")
public class Register extends HttpServlet {
	
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) {
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		String address=req.getParameter("address");
		
		try {
			PrintWriter out = res.getWriter();
			res.setContentType("text/html");
			Connection con = dbConnection.getConnection();
			if( con!=null && !con.isClosed()) {
				String insert_q = "insert into user values (?,?,?,?)";
				PreparedStatement ps = con.prepareStatement(insert_q);
				ps.setString(1, name);
				ps.setString(2, email);
				ps.setString(3, password);
				ps.setString(4, address);
				int flag = ps.executeUpdate();
				if(flag>0) {
					out.println("<h2 style='color:green'>Registration success</h2>");
					RequestDispatcher rd = req.getRequestDispatcher("Login.html");
					rd.forward(req, res);
				}else {
					out.println("<h2 style='color:red'>Registration failed</h2>");
					RequestDispatcher rd = req.getRequestDispatcher("register.html");
					rd.include(req, res);
				}
			}
			con.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			
		}
		
	}
}
