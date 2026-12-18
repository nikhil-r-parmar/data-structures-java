
// A read-only field allows outside code to read its value but not change it.
// A write-only field allows outside code to change its value but not read it directly.
// We control this through public methods.

class Student {
    private int rollNo = 101;
    private int marks = 80;

    public int getRollNo() {
        return rollNo;
    }

    public void setMarks(int newMarks)  {
        if(newMarks >= 0 && newMarks <= 100) {
            marks = newMarks;
        } else {
            System.out.println("Invalid Marks");
        }
    }

}

public class ReadWriteOnly {
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println("Roll Number: " + s.getRollNo());
        s.setMarks(90);
        s.setMarks(120);

    } 
}
