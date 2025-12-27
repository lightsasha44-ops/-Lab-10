import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // Создаем факультет
        Faculty fitpm = new Faculty("Факультет компьютерных наук");

        // Создаем институты (кафедры)
        Institute piit = new Institute("Программная инженерия и информационные технологии", "380");
        Institute is = new Institute("Информационные системы", "387");
        Institute tst = new Institute("Цифровые технологии", "311п");
        Institute itu = new Institute("Информационные технологии управления", "312п");
        Institute toizi = new Institute("Теоретические основы информатики и защиты информации", "297");

        // Так как в классе Faculty нет addInstitute, а в Institute нет связи с Faculty,
        // просто создаем массив институтов для вывода
        Institute[] institutes = {piit, is, tst, itu, toizi};

        // Создаем 5 реальных преподавателей кафедры ПиИТ
        ResearchAssociate emp1 = new ResearchAssociate(18451, "Вахтин Алексей Александрович",
                "Программная инженерия, веб-технологии");
        ResearchAssociate emp2 = new ResearchAssociate(23016, "Гавшин Алексей Леонидович",
                "Математическое моделирование, вычислительная математика");
        ResearchAssociate emp3 = new ResearchAssociate(2979, "Махортов Сергей Дмитриевич",
                "Системное программирование, операционные системы");
        ResearchAssociate emp4 = new ResearchAssociate(20355, "Михайлов Евгений Михайлович",
                "Базы данных, распределенные системы");
        ResearchAssociate emp5 = new ResearchAssociate(44016, "Нужных Алексей Васильевич",
                "Искусственный интеллект, машинное обучение");

        // Добавляем преподавателей в институт
        piit.addEmployee(emp1);
        piit.addEmployee(emp2);
        piit.addEmployee(emp3);
        piit.addEmployee(emp4);
        piit.addEmployee(emp5);

        // Также добавляем сотрудников на факультет
        fitpm.addEmployee(emp1);
        fitpm.addEmployee(emp2);
        fitpm.addEmployee(emp3);
        fitpm.addEmployee(emp4);
        fitpm.addEmployee(emp5);

        // Создаем курсы
        Course course1 = new Course(201, "Программная инженерия", 72.0f);
        Course course2 = new Course(202, "Математическое моделирование", 64.0f);
        Course course3 = new Course(203, "Системное программирование", 68.0f);
        Course course4 = new Course(204, "Базы данных", 80.0f);
        Course course5 = new Course(205, "Искусственный интеллект", 76.0f);
        Course course6 = new Course(206, "Веб-технологии", 60.0f);
        Course course7 = new Course(207, "Распределенные системы", 70.0f);

        // Создаем научные проекты
        Project project1 = new Project("Разработка интеллектуальной платформы для анализа образовательных данных",
                new Date(System.currentTimeMillis() - 1000000000L), null);
        Project project2 = new Project("Исследование методов оптимизации в распределенных вычислениях",
                new Date(System.currentTimeMillis() - 1500000000L), null);
        Project project3 = new Project("Разработка системы управления большими данными",
                new Date(System.currentTimeMillis() - 2000000000L), null);

        // Создаем записи об участии в проектах
        Participation part1 = new Participation(emp1, project1, 120);
        Participation part2 = new Participation(emp3, project2, 80);
        Participation part3 = new Participation(emp5, project3, 150);

        // Выводим список институтов
        System.out.println("ИНСТИТУТЫ (КАФЕДРЫ): \n");
        for (int i = 0; i < institutes.length; i++) {
            System.out.println((i+1) + ". " + institutes[i].getName() +
                    " (аудитория: " + institutes[i].getAddress() + ")");
        }
        System.out.println("\n" + "=".repeat(70) + "\n");

        // Выводим список сотрудников института ПиИТ
        ResearchAssociate[] piitEmployees = piit.getEmployees();
        System.out.println("СОТРУДНИКИ ИНСТИТУТА \"" + piit.getName().toUpperCase() + "\": \n");

        for (int i = 0; i < piitEmployees.length; i++) {
            ResearchAssociate employee = piitEmployees[i];

            System.out.println((i+1) + ". " + employee.getName());
            System.out.println("   ID: " + employee.getId());
            System.out.println("   Научное направление: " + employee.getFieldOfStudy());
            System.out.println("   Должность: " + employee.getPosition());
            System.out.println("   Телефон: " + (employee.getPhone() != null ? employee.getPhone() : "не указан"));

            // Выводим информацию о зарплате, если она установлена
            if (employee.getSalary() > 0) {
                System.out.println("   Зарплата: " + employee.getSalary());
            }

            if (i < piitEmployees.length - 1) {
                System.out.println("\n" + "-".repeat(70));
            }
        }

        System.out.println("\n" + "=".repeat(70));

        // Демонстрация работы методов
        System.out.println("\nДЕМОНСТРАЦИЯ РАБОТЫ МЕТОДОВ:");
        System.out.println("\n1. Выполнение работы сотрудниками:");
        emp1.performWork();
        emp2.performWork();

        System.out.println("\n2. Научные исследования:");
        emp1.doResearch();
        emp3.doResearch();

        System.out.println("\n3. Участие в проектах:");
        part1.displayParticipation();
        part2.displayParticipation();
        part3.displayParticipation();

        System.out.println("\n" + "=".repeat(70));

        // Статистика
        System.out.println("\nСТАТИСТИКА:");
        System.out.println("Факультет: " + fitpm.getName());
        System.out.println("Количество институтов: " + institutes.length);
        System.out.println("Количество сотрудников в институте ПиИТ: " + piitEmployees.length);
        System.out.println("Количество сотрудников на факультете: " + fitpm.getEmployeeCount());

        // Информация о проектах
        System.out.println("\nИНФОРМАЦИЯ О ПРОЕКТАХ:");
        project1.getProjectInfo();
        System.out.println();
        project2.getProjectInfo();
        System.out.println();
        project3.getProjectInfo();
    }
}