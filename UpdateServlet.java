package in.hrushiit.servlet;

import java.io.IOException;
import java.time.LocalDate;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.hrushiit.dao.userDAO;
import in.hrushiit.dto.UserDTO;

	@WebServlet("/update")
	public class UpdateServlet extends HttpServlet {

	    @Override
	    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws IOException {

	        int id = Integer.parseInt(request.getParameter("id"));
	        String name = request.getParameter("name");
	        String email = request.getParameter("email");
	        String password = request.getParameter("password");
	        String phno = request.getParameter("phno");

	        // DOB conversion
	        String dobStr = request.getParameter("dob");
	        LocalDate dob = LocalDate.parse(dobStr);

	        UserDTO user = new UserDTO();
	        user.setUserId(id);
	        user.setUserName(name);
	        user.setUserEmail(email);
	        user.setUserPassword(password);
	        user.setUserPhoneno(phno);
	        user.setUserDob(dob);

	        userDAO dao = new userDAO();
	        dao.updateUser(user);

	        response.sendRedirect("viewUsers");
	    }
	}


