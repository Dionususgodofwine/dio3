package recordstudent;

import java.time.LocalDate;
import java.time.Month;
import java.util.Scanner;

public class Student {

    // ==================== Поля класса ====================
    private String surname;     // фамилия
    private String name;        // имя
    private int classNumber;    // класс (например, 9, 10, 11)
    private LocalDate birthDate;// дата рождения
    private String gender;      // пол: "м" или "ж"

    // ==================== Статическое поле: массив объектов ====================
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

    // ==================== Конструкторы ====================

    // Конструктор 1: полный
    public Student(String surname, String name, int classNumber,
                   LocalDate birthDate, String gender) {
        setSurname(surname);
        setName(name);
        setClassNumber(classNumber);
        setBirthDate(birthDate);
        setGender(gender);
    }

    // Конструктор 2: пустой — ввод с клавиатуры
    public Student() {
        Scanner sc = new Scanner(System.in, "cp1251");
        System.out.print("Фамилия : ");
        setSurname(sc.nextLine());
        System.out.print("\tИмя : ");
        setName(sc.nextLine());
        System.out.print("\tКласс : ");
        setClassNumber(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("\tДата рождения (гггг-мм-дд) : ");
        setBirthDate(LocalDate.parse(sc.nextLine().trim()));
        System.out.print("\tПол (м/ж) : ");
        setGender(sc.nextLine());
    }

    // ==================== toString ====================
    @Override
//    public String toString() {
//        return String.format("Ученик: %-12s %-10s | класс: %2d | д.р.: %s | пол: %s",
//                surname, name, classNumber, birthDate, gender);
//    }
//
//    // ==================== Геттеры и сеттеры ====================
//
//    public String getSurname() { return surname; }
//    public void setSurname(String value) {
//        if (value == null || value.trim().isEmpty())
//            System.out.println("Недопустимое значение (фамилия)!");
//        else
//            this.surname = value.trim();
//    }
//
//    public String getName() { return name; }
//    public void setName(String value) {
//        if (value == null || value.trim().isEmpty())
//            System.out.println("Недопустимое значение (имя)!");
//        else
//            this.name = value.trim();
//    }
//
//    public int getClassNumber() { return classNumber; }
//    public void setClassNumber(int value) {
//        if (value < 1 || value > 11)
//            System.out.println("Недопустимое значение (класс 1..11)!");
//        else
//            this.classNumber = value;
//    }
//
//    public LocalDate getBirthDate() { return birthDate; }
//    public void setBirthDate(LocalDate value) {
//        if (value == null || value.isAfter(LocalDate.now()))
//            System.out.println("Недопустимое значение (дата рождения)!");
//        else
//            this.birthDate = value;
//    }
//
//    public String getGender() { return gender; }
//    public void setGender(String value) {
//        if (value == null || !(value.equals("м") || value.equals("ж")))
//            System.out.println("Недопустимое значение (пол: м/ж)!");
//        else
//            this.gender = value;
//    }
//
//    // ==================== Статические методы ====================
//
//    // Заполнение массива с клавиатуры
//    public static void fillStudents() {
//        Scanner sc = new Scanner(System.in, "cp1251");
//        System.out.print("Введите количество учеников => ");
//        int n = Integer.parseInt(sc.nextLine().trim());
//        if (n <= 0) { System.out.println("Некорректное количество!"); return; }
//        students = new Student[n];
//        System.out.println("Введите информацию об учениках:");
//        for (int i = 0; i < students.length; i++) {
//            System.out.println("Ученик " + (i + 1) + ":");
//            students[i] = new Student();
//        }
//    }
//
//    // Распечатка массива
//    public static void printStudents() {
//        System.out.println("\nСписок учеников:");
//        for (Student s : students)
//            System.out.println(s);
//    }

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
//    public static void sortBySurname() {
//        for (int i = 0; i < students.length - 1; i++) {
//            for (int j = 0; j < students.length - 1 - i; j++) {
//                if (students[j].getSurname()
//                        .compareToIgnoreCase(students[j + 1].getSurname()) > 0) {
//                    Student rab = students[j];
//                    students[j] = students[j + 1];
//                    students[j + 1] = rab;
//                }
//            }
//        }
//        System.out.println("\nОтсортированный по фамилиям список:");
//        for (Student s : students)
//            System.out.println(s);
//    }
}