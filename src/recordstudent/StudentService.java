package recordstudent;

import java.time.LocalDate;
import java.time.Month;
import java.util.Scanner;

public class StudentService {

    private static Student[] students;

    // ==================== Статический блок инициализации ====================
    static {
        students = new Student[] {
                new Student("Иванов",   "Пётр",   9,  LocalDate.of(2009, 3, 15),  "м"),
                new Student("Петрова",  "Анна",   9,  LocalDate.of(2009, 7, 22),  "ж"),
                new Student("Сидоров",  "Иван",   10, LocalDate.of(2008, 11, 5),  "м"),
                new Student("Кузнецова","Мария",  10, LocalDate.of(2008, 3, 30),  "ж"),
                new Student("Смирнов",  "Алексей",11, LocalDate.of(2007, 1, 12),  "м")
        };
    }
    // ==================== Статические методы ====================

    // Заполнение массива с клавиатуры
    public static void fillStudents() {
        Scanner sc = new Scanner(System.in, "cp1251");
        System.out.print("Введите количество учеников => ");
        int n = Integer.parseInt(sc.nextLine().trim());
        if (n <= 0) { System.out.println("Некорректное количество!"); return; }
        students = new Student[n];
        System.out.println("Введите информацию об учениках:");
        for (int i = 0; i < students.length; i++) {
            System.out.println("Ученик " + (i + 1) + ":");
            students[i] = new Student();
        }
    }

    // Распечатка массива
    public static void printStudents() {
        System.out.println("\nСписок учеников:");
        for (Student s : students)
            System.out.println(s);
    }

    // a) Список учеников, у которых день рождения в текущем месяце
    public static void birthdayInCurrentMonth() {
        Month current = LocalDate.now().getMonth();
        System.out.println("\nУченики с днём рождения в текущем месяце (" + current + "):");
        boolean found = false;
        for (Student s : students) {
            if (s.getBirthDate().getMonth() == current) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) System.out.println("Таких учеников нет.");
    }

    // b) Кого больше: мальчиков или девочек
    public static void compareGenders() {
        int boys = 0, girls = 0;
        for (Student s : students) {
            if ("м".equals(s.getGender())) boys++;
            else if ("ж".equals(s.getGender())) girls++;
        }
        System.out.println("\nМальчиков: " + boys + ", девочек: " + girls);
        if (boys > girls)      System.out.println("Мальчиков больше.");
        else if (girls > boys) System.out.println("Девочек больше.");
        else                   System.out.println("Мальчиков и девочек поровну.");
    }

    // c) Сортировка учеников по фамилиям (пузырьком)
    public static void sortBySurname() {
        for (int i = 0; i < students.length - 1; i++) {
            for (int j = 0; j < students.length - 1 - i; j++) {
                if (students[j].getSurname()
                        .compareToIgnoreCase(students[j + 1].getSurname()) > 0) {
                    Student rab = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = rab;
                }
            }
        }
        System.out.println("\nОтсортированный по фамилиям список:");
        for (Student s : students)
            System.out.println(s);
    }
    public static void findStudentBySurname(String surname) {
        System.out.println("\nПоиск ученика по фамилии: " + surname);
        boolean found = false;
        for (Student s : students) {
            if (s.getSurname().equalsIgnoreCase(surname)) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) System.out.println("Ученик с такой фамилией не найден.");
    }
    public static Student searchBySurname(String surname) {
        System.out.println("Поиск ученика: " + surname);
        for (int i = 0; i < students.length; i++) {
            if (students[i].getSurname().equals(surname)) {
                return students[i];
            }
        }
        return null;
    }
}
