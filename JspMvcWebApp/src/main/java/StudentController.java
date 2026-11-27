

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/StudentController")
public class StudentController extends HttpServlet {
	
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		int roll = Integer.parseInt(request.getParameter("sroll"));
		String name = request.getParameter("sname");
		int marks = Integer.parseInt(request.getParameter("smarks"));
		
		Student s = new Student();
		s.setRoll(roll);
		s.setName(name);
		s.setMarks(marks);
		
		HttpSession session = request.getSession();
		session.setAttribute("roll", roll);
		session.setAttribute("name", name);
		session.setAttribute("marks", marks);
		
		response.sendRedirect("/JspMvcWebApp/data.jsp");
	}

}
