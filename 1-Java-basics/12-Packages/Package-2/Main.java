
// Create a small college management program using separate packages based on responsibility.

import com.college.student.*;
import com.college.teacher.*;

public class Main {
   public static void main(String[] args) {
      com.college.student.Student student = new com.college.student.Student("Rahul", 101);
      com.college.teacher.Teacher teacher = new com.college.teacher.Teacher("Neha");

      student.display();
      teacher.display();
   } 
}
