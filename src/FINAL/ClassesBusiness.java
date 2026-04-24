package FINAL; //Makhmud Balaev
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
public class ClassesBusiness {

    public List<ClassesBean> getAllClasses() throws Exception {
        DBUtil db = new DBUtil();
        List<ClassesBean> list = new ArrayList<>();
        db.connectDB();
        ResultSet rs = db.getQuery(
            "SELECT courseId, title FROM Course ORDER BY courseId"
        );

        while (rs.next()) {
            list.add(new ClassesBean(
                rs.getString("courseId"),
                rs.getString("title")
            ));
        }

        db.closeConn();
        return list;
    }
}
