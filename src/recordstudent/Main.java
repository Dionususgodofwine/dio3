package recordstudent;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in, "cp1251");

        cycle:
        while (true) {
            System.out.println("\n===== МЕНЮ =====");
            System.out.println("1. Заполнить массив учеников");
            System.out.println("2. Распечатать список");
            System.out.println("3. Ученики с днём рождения в текущем месяце");
            System.out.println("4. Кого больше: мальчиков или девочек");
            System.out.println("5. Упорядочить учеников по фамилиям");
            System.out.println("6. Поиск ученика по фамилии");
            System.out.println("7. Выход");
            System.out.print("Выберите пункт меню (1..7): ");
            System.out.println("6. Поиск (searchBySurname)");
            System.out.println("7. Выход");
            System.out.print("Выберите пункт меню (1..7): ");

            int c;
            try {
                c = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Введите число!");
                continue;
            }

            switch (c) {
                case 1: Student.fillStudents(); break;
                case 2: Student.printStudents(); break;
                case 3: Student.birthdayInCurrentMonth(); break;
                case 4: Student.compareGenders(); break;
                case 5: Student.sortBySurname(); break;
                case 6:
                    System.out.print("Введите фамилию: ");
                    StudentService.findStudentBySurname(sc.nextLine().trim());
                    break;
                case 7: break cycle;
                default:
                case 6:
                    System.out.print("Введите фамилию: ");
                    Student found = StudentService.searchBySurname(sc.nextLine().trim());
                    System.out.println(found != null ? found : "Не найден.");
                    break;
                case 7: break cycle;                default:
                    System.out.println("Нет такого пункта.");
            }
        }
        System.out.println("Программа завершена.");
    }
}