

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/register")
public class register extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		String city=request.getParameter("city");
		model m=new model();
		m.setName(name);
		m.setEmail(email);
		m.setPassword(password);
		m.setCity(city);
		int rows = 0;
		try {
			rows = m.register();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		HttpSession session = request.getSession();
		session.setAttribute("name", name);
		if(rows==0){
		    response.sendRedirect(request.getContextPath()+"/failuer.jsp");
		}else {
		    response.sendRedirect(request.getContextPath()+"/success.jsp");
		}
	}

}
