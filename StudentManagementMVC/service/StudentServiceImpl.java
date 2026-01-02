package StudentManagementMVC.service;

import StudentManagementMVC.dao.StudentDAO;
import StudentManagementMVC.dao.StudentDAOImpl;
import StudentManagementMVC.exception.DuplicateStudentException;
import StudentManagementMVC.exception.ValidationException;
import StudentManagementMVC.model.Student;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class StudentServiceImpl implements StudentService {
    private StudentDAO studentDAO = new StudentDAOImpl();

    @Override
    public void addStudent(Student student) throws DuplicateStudentException, ValidationException {
        // Validation Rules
        if (studentDAO.getStudentByEno(student.getEno()) != null) {
            throw new DuplicateStudentException("Student with Eno " + student.getEno() + " already exists.");
        }
        if (student.getPercentage() <= 0) {
            throw new ValidationException("Percentage must be positive.");
        }
        if (student.getSem() <= 0) { // Assuming semester implies a number > 0.
             throw new ValidationException("Semester must be greater than 0");
        }
        if (student.getBranch() == null || student.getBranch().trim().isEmpty()) {
            throw new ValidationException("Branch cannot be empty.");
        }
        
        // Add to DAO
        studentDAO.addStudent(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    @Override
    public Student getStudentByEno(int eno) {
        return studentDAO.getStudentByEno(eno);
    }

    @Override
    public void updateStudentBranch(int eno, String newBranch) {
        if (newBranch == null || newBranch.trim().isEmpty()) {
            throw new ValidationException("New branch cannot be empty.");
        }
        boolean updated = studentDAO.updateStudentBranch(eno, newBranch);
        if (!updated) {
            System.out.println("Student with Eno " + eno + " not found to update.");
        }
    }

    @Override
    public void deleteStudent(int eno) {
        boolean deleted = studentDAO.deleteStudent(eno);
        if (!deleted) {
            System.out.println("Student with Eno " + eno + " not found to delete.");
        }
    }

    @Override
    public List<Student> getSortedStudents(String criteria) {
        List<Student> list = studentDAO.getAllStudents();
        // Default sort by eno, can be extended for other fields
        // For simplicity, let's just sort by percentage descending as "Rank" or by Eno ascending.
        // The requirement just says "Display Sorted Students", typically implies sorting by Eno or Name.
        // Let's sort by Eno.
        Collections.sort(list, Comparator.comparingInt(Student::getEno));
        return list;
    }
}
