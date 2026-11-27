

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/CookieServlet")
public class CookieServlet extends HttpServlet {
	
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String op = request.getParameter("operation");
		PrintWriter out = response.getWriter();
		
		if("create".equals(op)) {
			Cookie c = new Cookie("name", "akib");
			response.addCookie(c);
			
			out.println("Cookie For name Added Successfully");
		}else if("retrieve".equals(op)) {
			Cookie cookies[] = request.getCookies();
			if(cookies != null) {
				for(Cookie c : cookies) {
					if(c.getName().equals("name")) {
						out.println(c.getName() + " : "+c.getValue());
					}
				}
			}else {
				out.println("Cookies Are Not Available");
			}
		}else if("delete".equals(op)) {
			Cookie c = new Cookie("name", "");
			c.setMaxAge(0);
			
			response.addCookie(c);
			
			out.println("Cookie Deleted SuccessFully");
		}else {
			out.println("Something Went Wrong please verify the operation");
		}
		
	}

}
