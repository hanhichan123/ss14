package ss14_cb1.ss14_cb2;

import ss14_cb1.studentCall.StudentCallDB;
import ss14_cb1.studentProduct.StudentProduct;

public class ss14_cb2 {
    public static void main(String[] args) {
        StudentCallDB student =  new StudentCallDB();
        StudentProduct studentProduct = new StudentProduct(1,"Nguyễn văn A",21);
        student.updateStudent(studentProduct);
    }
}
