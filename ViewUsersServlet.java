package in.hrushiit.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.hrushiit.dao.userDAO;
import in.hrushiit.dto.UserDTO;

@WebServlet("/viewUsers")
public class ViewUsersServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        userDAO dao = new userDAO();
        List<UserDTO> users = dao.getUsers();

        // 🔍 Debug (keep this temporarily)
        System.out.println("Users size: " + users.size());

        // send data to JSP
        req.setAttribute("users", users);

        // forward to JSP
        req.getRequestDispatcher("/viewUsers.jsp").forward(req, res);
    }
}