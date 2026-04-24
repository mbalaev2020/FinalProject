package FINAL; //makhmud Balaev
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EnrollBusiness implements MyEnrollInterface {

    private static String esc(String s) {
        return (s == null) ? "" : s.replace("'", "''").trim();
    }

    @Override
    public List<EnrollBean> getEnrolledClasses(String ssn) throws Exception {

        DBUtil db = new DBUtil();
        List<EnrollBean> list = new ArrayList<>();

        try {
            db.connectDB();

            String sql =
                "SELECT e.courseId, c.title, e.grade " +
                "FROM Enrollment e " +
                "INNER JOIN Course c ON e.courseId = c.courseId " +
                "WHERE e.ssn = '" + esc(ssn) + "' " +
                "ORDER BY e.courseId";

            ResultSet rs = db.getQuery(sql);

            while (rs != null && rs.next()) {
                list.add(
                    new EnrollBean(
                        rs.getString("courseId"),
                        rs.getString("title"),
                        rs.getString("grade")
                    )
                );
            }

            return list;

        } finally {
            try { db.closeConn(); } catch (Exception ignore) {}
        }
    }

    @Override
    public boolean isAlreadyEnrolled(String ssn, String courseId) throws Exception {

        DBUtil db = new DBUtil();

        try {
            db.connectDB();

            String sql =
                "SELECT 1 FROM Enrollment " +
                "WHERE ssn='" + esc(ssn) + "' " +
                "AND courseId='" + esc(courseId) + "'";

            ResultSet rs = db.getQuery(sql);
            return rs != null && rs.next();

        } finally {
            try { db.closeConn(); } catch (Exception ignore) {}
        }
    }

    @Override
    public void enroll(String ssn, String courseId, String grade) throws Exception {

        DBUtil db = new DBUtil();

        try {
            db.connectDB();

            String sql =
                "INSERT INTO Enrollment (ssn, courseId, grade) VALUES (" +
                "'" + esc(ssn) + "'," +
                "'" + esc(courseId) + "'," +
                "'" + esc(grade) + "'" +
                ")";

            db.updateValues(sql);

        } finally {
            try { db.closeConn(); } catch (Exception ignore) {}
        }
    }

    @Override
    public void drop(String ssn, String courseId) throws Exception {

        DBUtil db = new DBUtil();

        try {
            db.connectDB();

            String sql =
                "DELETE FROM Enrollment " +
                "WHERE ssn='" + esc(ssn) + "' " +
                "AND courseId='" + esc(courseId) + "'";

            db.updateValues(sql);

        } finally {
            try { db.closeConn(); } catch (Exception ignore) {}
        }
    }
}
