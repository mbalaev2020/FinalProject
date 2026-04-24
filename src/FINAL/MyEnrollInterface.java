package FINAL;   //Makkhmud Balaev
import java.util.List;
public interface MyEnrollInterface {
    List<EnrollBean> getEnrolledClasses(String ssn) throws Exception;
    boolean isAlreadyEnrolled(String ssn, String courseID) throws Exception;
    void enroll(String ssn, String courseID, String grade) throws Exception;
    void drop(String ssn, String courseID) throws Exception;
}
