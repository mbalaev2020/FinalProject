package FINAL; //makhmud balaev
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.ResultSet;

@WebServlet("/dropClass")
public class dropClass extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String ssn = request.getParameter("ssn");
        String courseID = request.getParameter("courseID");

        DBUtil db = new DBUtil();

        try {
            db.connectDB();

            // 1️⃣ Check if enrollment exists
            String checkSql =
                "SELECT * FROM Enrollment " +
                "WHERE ssn='" + ssn + "' AND courseID='" + courseID + "'";

            ResultSet rs = db.getQuery(checkSql);

            if (!rs.next()) {
                request.setAttribute(
                    "errorMessage",
                    "No course exist for the student to drop."
                );
                request.getRequestDispatcher(
                    "/WEB-INF/Errors/enrollDropError.jsp"
                ).forward(request, response);
                return;
            }

            // 2️⃣ Drop the class
            String deleteSql =
                "DELETE FROM Enrollment " +
                "WHERE ssn='" + ssn + "' AND courseID='" + courseID + "'";

            db.updateValues(deleteSql);

            // 3️⃣ Reload registration page
            response.sendRedirect(
                request.getContextPath() + "/validateLogin?ssn=" + ssn
            );

        } catch (Exception e) {
            request.setAttribute(
                "errorMessage",
                "Unable to drop class."
            );
            request.getRequestDispatcher(
                "/WEB-INF/Errors/enrollDropError.jsp"
            ).forward(request, response);
        } finally {
            try { db.closeConn(); } catch (Exception ignore) {}
        }
    }
}
