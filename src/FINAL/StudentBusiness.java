package FINAL; //makhmud balaev
import java.sql.ResultSet;
public class StudentBusiness implements MyStudentInterface {
    private static String esc(String s) {
        return (s == null) ? "" : s.replace("'", "''").trim();
    }

    @Override
    public Student getStudent(String ssn) throws Exception {
        DBUtil db = new DBUtil();
        try {
            db.connectDB();

            ResultSet rs = db.getQuery(
                "SELECT * FROM Students WHERE ssn='" + esc(ssn) + "'"
            );

            if (rs != null && rs.next()) {
                return new Student(
                    rs.getString("ssn"),
                    rs.getString("firstName"),
                    rs.getString("mi"),
                    rs.getString("lastName"),
                    (rs.getDate("birthDate") == null 
                        ? null 
                        : rs.getDate("birthDate").toString()),
                    rs.getString("street"),
                    rs.getString("phone"),
                    rs.getString("zipcode"),
                    rs.getString("deptId")
                );
            }
            return null;

        } finally {
            try { db.closeConn(); } catch (Exception ignore) {}
        }
    }
}
