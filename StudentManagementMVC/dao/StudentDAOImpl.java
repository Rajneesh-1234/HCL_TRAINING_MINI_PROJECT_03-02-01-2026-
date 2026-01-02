package StudentManagementMVC.dao;

import StudentManagementMVC.model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentDAOImpl implements StudentDAO {
    private List<Student> students = new ArrayList<>();

    @Override
    public boolean addStudent(Student student) {
        return students.add(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return new ArrayList<>(students); // Return copy to protect internal list
    }

    @Override
    public Student getStudentByEno(int eno) {
        for (Student s : students) {
            if (s.getEno() == eno) {
                return s;
            }
        }
        return null;
    }

    @Override
    public boolean updateStudentBranch(int eno, String newBranch) {
        Student s = getStudentByEno(eno);
        if (s != null) {
            s.setBranch(newBranch);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteStudent(int eno) {
        Student s = getStudentByEno(eno);
        if (s != null) {
            return students.remove(s);
        }
        return false;
    }
}
