package FINAL; //makhmud balaev
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/validateLogin")
public class validateLogin extends HttpServlet {

    private void handle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String ssn = request.getParameter("ssn");

        try {
            StudentBusiness sb = new StudentBusiness();
            Student student = sb.getStudent(ssn);

            if (student == null) {
                request.setAttribute("errorMessage", ssn + " doesn't exist in our database");
                request.getRequestDispatcher("/WEB-INF/Errors/loginError.jsp").forward(request, response);
                return;
            }

            HttpSession session = request.getSession();
            session.setAttribute("ssn", ssn);

            EnrollBusiness eb = new EnrollBusiness();
            List<EnrollBean> enrolledClasses = eb.getEnrolledClasses(ssn);

            request.setAttribute("ssn", ssn);
            request.setAttribute("studentName", student.getFname() + " " + student.getLname());
            request.setAttribute("studentPhone", student.getPhone());
            request.setAttribute("enrolledClasses", enrolledClasses);

            request.getRequestDispatcher("/myRegist.jsp").forward(request, response);

        } catch (Exception ex) {
            request.setAttribute("errorMessage", "System error. Please try again.");
            request.getRequestDispatcher("/WEB-INF/Errors/loginError.jsp").forward(request, response);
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
