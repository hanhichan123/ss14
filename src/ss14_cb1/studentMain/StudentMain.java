package ss14_cb1.studentMain;

import ss14_cb1.studentCall.StudentCallDB;
import ss14_cb1.studentProduct.StudentProduct;

import java.util.Arrays;
import java.util.List;

public class StudentMain {
    public static void main(String[] args) {
        StudentCallDB studentCallDB =  new StudentCallDB();
        List<StudentProduct> students = Arrays.asList(
                new StudentProduct(0,"Nguyễn văn A", 20),
                new StudentProduct(0,"Trần thị B", 22),
                new StudentProduct(0,"Lê Văn C", 19)
        );
        studentCallDB.addStudents(students);
    }
}
