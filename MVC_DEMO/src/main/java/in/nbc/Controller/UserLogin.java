package in.nbc.Controller;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.nbc.DBCon.dbConnection;
import in.nbc.Entities.User;
@WebServlet("/login")
public class UserLogin extends HttpServlet {
	
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) {
		
		String email=req.getParameter("userid");
		String password=req.getParameter("password");
		System.out.println(email+password);
		try {
			PrintWriter out = res.getWriter();
			res.setContentType("text/html");
			Connection con = dbConnection.getConnection();
			if( con!=null && !con.isClosed()) {
				String select_q = "select * from user where email=? AND password=?";
				PreparedStatement ps = con.prepareStatement(select_q);
				ps.setString(1, email);
				ps.setString(2, password);
				
				ResultSet rs = ps.executeQuery();
				if(rs.next()) {
					User user = new User(rs.getString("name"),rs.getString("email"),rs.getString("password"),rs.getString("address"));
					HttpSession session = req.getSession();
					session.setAttribute("loggedInUser", user);
					out.println("<h2 style='color:green'>Login success</h2>");
					RequestDispatcher rd = req.getRequestDispatcher("profile.jsp");
					rd.forward(req, res);
				}else {
					out.println("<h2 style='color:red'>Login failed</h2>");
					RequestDispatcher rd = req.getRequestDispatcher("Login.html");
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
