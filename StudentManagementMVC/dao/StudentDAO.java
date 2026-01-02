package StudentManagementMVC.dao;

import StudentManagementMVC.model.Student;
import java.util.List;

public interface StudentDAO {
    boolean addStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentByEno(int eno);
    boolean updateStudentBranch(int eno, String newBranch);
    boolean deleteStudent(int eno);
}
