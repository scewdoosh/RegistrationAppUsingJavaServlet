

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/Register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String animal = request.getParameter("animal");
		
		Model model = new Model();
		model.setName(name);
		model.setEmail(email);
		model.setPassword(password);
		model.setAnimal(animal);
		
		HttpSession session = request.getSession();
		session.setAttribute("name", name);
		session.setAttribute("email", email);
		session.setAttribute("password", password);
		session.setAttribute("animal", animal);
		
		
		int rowAffected = model.register();
		if(rowAffected == 0) {
			response.sendRedirect("/RegistrationApplication/failure.jsp");
		}else {
			response.sendRedirect("/RegistrationApplication/success.jsp");
		}
	}

}
