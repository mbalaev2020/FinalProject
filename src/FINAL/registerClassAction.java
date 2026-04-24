package FINAL; //makhmud Balaev
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/registerClassAction")
public class registerClassAction extends HttpServlet {


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String ssn = request.getParameter("ssn");
        String courseID = request.getParameter("courseID");
        String grade = request.getParameter("grade");

        try {
            EnrollBusiness eb = new EnrollBusiness();

            
            if (eb.isAlreadyEnrolled(ssn, courseID)) {
                request.setAttribute(
                        "errorMessage",
                        "Enrollment error: Course " + courseID + " is already registered."
                );
                request.setAttribute("ssn", ssn);

                request.getRequestDispatcher(
                        "/WEB-INF/Errors/enrollRegisterError.jsp"
                ).forward(request, response);
                return;
            }

            // ✅ Enroll student
            eb.enroll(ssn, courseID, grade);

            // ✅ Go back to My Registration page
            response.sendRedirect(
                    request.getContextPath() + "/validateLogin?ssn=" + ssn
            );

        } catch (Exception e) {
            request.setAttribute(
                    "errorMessage",
                    "System error while enrolling. Please try again."
            );
            request.setAttribute("ssn", ssn);

            request.getRequestDispatcher(
                    "/WEB-INF/Errors/enrollRegisterError.jsp"
            ).forward(request, response);
        }
    }
}
