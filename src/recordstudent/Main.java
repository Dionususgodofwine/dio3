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
            System.out.println("6. Поиск (searchBySurname)");
            System.out.println("7. Поиск по фамилии (findStudentBySurname)");
            System.out.println("8. Выход");
            System.out.print("Выберите пункт меню (1..8): ");

            int c;
            try {
                c = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Введите число!");
                continue;
            }

            switch (c) {
                case 1: StudentService.fillStudents(); break;
                case 2: StudentService.printStudents(); break;
                case 3: StudentService.birthdayInCurrentMonth(); break;
                case 4: StudentService.compareGenders(); break;
                case 5: StudentService.sortBySurname(); break;
                case 6:
                    System.out.print("Введите фамилию: ");
                    Student found = StudentService.searchBySurname(sc.nextLine().trim());
                    System.out.println(found != null ? found : "Не найден.");
                    break;
                case 7:
                    System.out.print("Введите фамилию: ");
                    StudentService.findStudentBySurname(sc.nextLine().trim());
                    break;
                case 8: break cycle;                default:
                    System.out.println("Нет такого пункта.");
            }
        }
        System.out.println("Программа завершена.");
    }
}