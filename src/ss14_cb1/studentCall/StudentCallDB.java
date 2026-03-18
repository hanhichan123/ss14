package ss14_cb1.studentCall;

import ss14_cb1.studentProduct.StudentProduct;
import ss14_cb1.studentconn.StudentConn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class StudentCallDB {
    public void addStudents(List<StudentProduct> students) {
        Connection conn = null;
        CallableStatement callStmt = null;
        try {
            conn = StudentConn.getConnection();
            if (conn != null) {
                conn.setAutoCommit(false);
                for (StudentProduct student : students) {
                    callStmt = conn.prepareCall("{call add_students(?,?)}");
                    callStmt.setString(1, student.getStudentName());
                    callStmt.setInt(2, student.getStudentAge());
                    callStmt.executeUpdate();
                }
                conn.commit();
                System.out.println("Đã thêm sinh viên thành công");

            }
        } catch (SQLException ex) {
            try {
                if(conn != null){
                    conn.rollback();
                }
                System.err.println("Có lỗi !!!");
            } catch (SQLException exception) {
                exception.printStackTrace();
            }
            ex.printStackTrace();
        }
    }
    public void updateStudent(StudentProduct student) {
        Connection conn =  null;
        CallableStatement callStmt = null;
        try {
            conn = StudentConn.getConnection();
            if (conn != null) {
                conn.setAutoCommit(false);
                callStmt =  conn.prepareCall("{call update_student(?,?,?)}");
                callStmt.setInt(1, student.getStudentID());
                callStmt.setString(2, student.getStudentName());
                callStmt.setInt(3, student.getStudentAge());
                callStmt.executeUpdate();
                conn.commit();
                System.out.println("Cập nhật sinh viên thành công");

            }
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
                System.err.println("Có lỗi !!!");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }
    }
}
