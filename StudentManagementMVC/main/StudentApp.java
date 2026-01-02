package StudentManagementMVC.main;

import StudentManagementMVC.controller.StudentController;

public class StudentApp {
    public static void main(String[] args) {
        StudentController controller = new StudentController();
        controller.start();
    }
}
