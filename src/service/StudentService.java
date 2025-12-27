package service;

import model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public boolean removeStudentById(int id) {
        return students.removeIf(s -> s.getId() == id);
    }

    public Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public boolean updateStudent(int id, String name, int age, String major) {
        Student s = findStudentById(id);
        if (s != null) {
            s.setName(name);
            s.setAge(age);
            s.setMajor(major);
            return true;
        }
        return false;
    }

    public int getStudentCount() {
        return students.size();
    }

    public void printAllStudents() {
        if (students.isEmpty()) {
            System.out.println("Список студентов пуст");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public List<Student> getStudents() {
        return students;
    }
}
