package FINAL; //Makhmud Balev

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/registerClass")
public class registerClass extends HttpServlet {

    private void handle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            HttpSession session = request.getSession(false);

            if (session == null || session.getAttribute("ssn") == null) {
                request.setAttribute("errorMessage", "Session expired. Please login again.");
                request.getRequestDispatcher("/WEB-INF/Errors/loginError.jsp").forward(request, response);
                return;
            }

            String ssn = (String) session.getAttribute("ssn");

            ClassesBusiness cb = new ClassesBusiness();
            List<ClassesBean> classes = cb.getAllClasses();

            request.setAttribute("ssn", ssn);
            request.setAttribute("classes", classes);

            RequestDispatcher rd = request.getRequestDispatcher("/enroll.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            request.setAttribute("errorMessage", "System error. Please try again.");
            request.getRequestDispatcher("/WEB-INF/Errors/enrollRegisterError.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        handle(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        handle(request, response);
    }
}
