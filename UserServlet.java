package in.hrushiit.servlet;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.hrushiit.dao.userDAO;
import in.hrushiit.dto.UserDTO;

@WebServlet("/user")
public class UserServlet extends HttpServlet{
	
   @Override
   protected void doGet(HttpServletRequest req, HttpServletResponse res)throws IOException, ServletException {
	     userDAO userdao = new userDAO();
		 List<UserDTO> users =userdao.getUsers();
		 
		 req.setAttribute("users", users);
		 req.getRequestDispatcher("/viewUsers.jsp").forward(req, res);
		 
   }
   @Override
   protected void doPost(HttpServletRequest req, HttpServletResponse res)throws IOException, ServletException {
	   //capture form data
	   String name =req.getParameter("name");
	   String email =req.getParameter("email");
	   String password = req.getParameter("password");
	   String phno =req.getParameter("phno");
	   //String dob = req.getParameter("dob");
	   
	   //set form data to userDTO object for transfer
	   UserDTO user =new UserDTO();
	   user.setUserName(name);
	   user.setUserEmail(email);
	   user.setUserPassword(password);
	   user.setUserPhoneno(phno);
	  // Convert DOB String → sql.Date
	   String dob1 = req.getParameter("dob");
	   LocalDate localDob = LocalDate.parse(dob1);
	   user.setUserDob(localDob);
	   //call dao method
	   userDAO dao = new userDAO();
	   boolean isSaved = dao.saveUser(user);
	   
	   String msg =null;
	   if(isSaved) {
		   msg ="user Saved";
	   }
	   else {
		   msg = "user not saved";
	   }
	   
	   //setting msg to display on index page
	   req.setAttribute("msg", msg);
	   req.getRequestDispatcher("/index.jsp").forward(req, res);
	   
   }
   

}
