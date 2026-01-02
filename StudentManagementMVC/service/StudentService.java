package StudentManagementMVC.service;

import StudentManagementMVC.model.Student;
import StudentManagementMVC.exception.DuplicateStudentException;
import StudentManagementMVC.exception.ValidationException;
import java.util.List;

public interface StudentService {
    void addStudent(Student student) throws DuplicateStudentException, ValidationException;
    List<Student> getAllStudents();
    Student getStudentByEno(int eno);
    void updateStudentBranch(int eno, String newBranch) ;
    void deleteStudent(int eno);
    List<Student> getSortedStudents(String criteria);
}
