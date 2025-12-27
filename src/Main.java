import model.Student;
import service.StudentService;
import util.InputUtil;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentService studentService = new StudentService();

        // Примеры студентов
        studentService.addStudent(new Student(1, "Иван Иванов", 20, "Информатика"));
        studentService.addStudent(new Student(2, "Мария Петрова", 21, "Математика"));
        studentService.addStudent(new Student(3, "Алексей Сидоров", 19, "Физика"));

        System.out.println("Добро пожаловать в систему управления студентами!");

        while (true) {
            printMenu();

            int choice = InputUtil.readInt(scanner, "Выберите действие: ");

            switch (choice) {
                case 1:
                    addStudent(scanner, studentService);
                    break;
                case 2:
                    removeStudent(scanner, studentService);
                    break;
                case 3:
                    studentService.printAllStudents();
                    break;
                case 4:
                    findStudent(scanner, studentService);
                    break;
                case 5:
                    updateStudent(scanner, studentService);
                    break;
                case 6:
                    System.out.println("Всего студентов: " + studentService.getStudentCount());
                    break;
                case 7:
                    System.out.println("Выход из программы...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный выбор. Введите число от 1 до 7.");
            }

            System.out.println("\nНажмите Enter для продолжения...");
            scanner.nextLine();
        }
    }

    private static void printMenu() {
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1. Добавить студента");
        System.out.println("2. Удалить студента по ID");
        System.out.println("3. Показать всех студентов");
        System.out.println("4. Найти студента по ID");
        System.out.println("5. Обновить данные студента");
        System.out.println("6. Показать количество студентов");
        System.out.println("7. Выйти");
    }

    private static void addStudent(Scanner scanner, StudentService service) {
        int id = InputUtil.readInt(scanner, "Введите ID студента: ");

        if (service.findStudentById(id) != null) {
            System.out.println("Студент с ID " + id + " уже существует!");
            return;
        }

        String name = InputUtil.readString(scanner, "Введите имя студента: ");
        int age = InputUtil.readInt(scanner, "Введите возраст студента: ");
        String major = InputUtil.readString(scanner, "Введите специальность студента: ");

        service.addStudent(new Student(id, name, age, major));
        System.out.println("Студент успешно добавлен!");
    }

    private static void removeStudent(Scanner scanner, StudentService service) {
        int id = InputUtil.readInt(scanner, "Введите ID студента для удаления: ");

        if (service.removeStudentById(id)) {
            System.out.println("Студент с ID " + id + " удален.");
        } else {
            System.out.println("Студент с ID " + id + " не найден.");
        }
    }

    private static void findStudent(Scanner scanner, StudentService service) {
        int id = InputUtil.readInt(scanner, "Введите ID студента для поиска: ");

        Student student = service.findStudentById(id);
        if (student != null) {
            System.out.println("Найден студент: " + student);
        } else {
            System.out.println("Студент с ID " + id + " не найден.");
        }
    }

    private static void updateStudent(Scanner scanner, StudentService service) {
        int id = InputUtil.readInt(scanner, "Введите ID студента для обновления: ");

        String name = InputUtil.readString(scanner, "Введите новое имя: ");
        int age = InputUtil.readInt(scanner, "Введите новый возраст: ");
        String major = InputUtil.readString(scanner, "Введите новую специальность: ");

        if (service.updateStudent(id, name, age, major)) {
            System.out.println("Данные студента обновлены!");
        } else {
            System.out.println("Студент с ID " + id + " не найден.");
        }
    }
}
