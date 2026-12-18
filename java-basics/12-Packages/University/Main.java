
// Create a small student information program using one named package and one Main class in the default package.
// import com.college.student.StudentRecord;
import com.college.student.*;
import com.college.teacher.*;

public class Main {
    public static void main(String[] args) {
        // StudentRecord s = new StudentRecord("Rahul", 101);
        // s.displayDetails();

        com.college.student.Profile profile = new com.college.student.Profile("Rahul");
        profile.display();

        com.college.teacher.Profile profile2 = new com.college.teacher.Profile("Neha");
        profile2.display();
    }
}
