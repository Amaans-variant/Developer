public class Student {
    int StudentId;
    int StudentMark;

    public Student(int StudentId, int StudentMark){
        this.StudentId = StudentId;
        this.StudentMark = StudentMark;
        System.out.println("Student ID is: " +this.StudentId);
        System.out.println("Student Mark is: " +this.StudentMark);
    }
}
