import java.util.*;
import java.util.function.*;
import java.time.LocalDate;
import java.util.stream.*;

// Класс HeavyBox для задания 3
class HeavyBox {
    private double weight;

    public HeavyBox(double weight) {
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "HeavyBox{weight=" + weight + "}";
    }
}

// Класс Phone для задания 7
class Phone {
    private String value;
    private String type; // "стационарный" или "мобильный"

    public Phone(String value, String type) {
        this.value = value;
        this.type = type;
    }

    public String getValue() {
        return value;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Phone{value='" + value + "', type='" + type + "'}";
    }
}

// Класс Client для задания 7
class Client {
    private static int nextId = 1;
    private int id;
    private String name;
    private int age;
    private List<Phone> phones;

    public Client(String name, int age, List<Phone> phones) {
        this.id = nextId++;
        this.name = name;
        this.age = age;
        this.phones = phones;
    }

    // Геттеры
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public List<Phone> getPhones() { return phones; }

    @Override
    public String toString() {
        return "Client{id=" + id + ", name='" + name + "', age=" + age +
                ", phones=" + phones + "}";
    }
}

// Класс Student для задания 8
class Student {
    private static int nextId = 1;
    private int id;
    private String lastName;
    private String firstName;
    private String middleName;
    private LocalDate birthDate;
    private String address;
    private String phone;
    private String faculty;
    private int course;
    private String group;

    // Конструкторы
    public Student(String lastName, String firstName, String middleName,
                   LocalDate birthDate, String faculty, int course) {
        this.id = nextId++;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.birthDate = birthDate;
        this.faculty = faculty;
        this.course = course;
        this.group = faculty.substring(0, 3).toUpperCase() + "-" + course;
    }

    public Student(String lastName, String firstName, String middleName,
                   LocalDate birthDate, String address, String phone,
                   String faculty, int course, String group) {
        this.id = nextId++;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.birthDate = birthDate;
        this.address = address;
        this.phone = phone;
        this.faculty = faculty;
        this.course = course;
        this.group = group;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }

    public int getCourse() { return course; }
    public void setCourse(int course) { this.course = course; }

    public String getGroup() { return group; }
    public void setGroup(String group) { this.group = group; }

    @Override
    public String toString() {
        return String.format("Student{id=%d, name='%s %s %s', birthDate=%s, faculty='%s', course=%d, group='%s'}",
                id, lastName, firstName, middleName, birthDate, faculty, course, group);
    }
}

public class CompleteAssignment {

    // Методы для задания 6 (Stream API)

    // a. Среднее значение списка целых чисел
    public static OptionalDouble averageOfList(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .average();
    }

    // b. Строки в верхний регистр с префиксом "new"
    public static List<String> toUpperCaseWithPrefix(List<String> strings) {
        return strings.stream()
                .map(s -> "new" + s.toUpperCase())
                .collect(Collectors.toList());
    }

    // c. Квадраты уникальных элементов
    public static List<Integer> squaresOfUniqueElements(List<Integer> numbers) {
        return numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .map(entry -> entry.getKey() * entry.getKey())
                .collect(Collectors.toList());
    }

    // d. Строки начинающиеся с заданной буквы, отсортированные по алфавиту
    public static List<String> filterAndSort(Collection<String> strings, char letter) {
        return strings.stream()
                .filter(s -> !s.isEmpty() && s.charAt(0) == letter)
                .sorted()
                .collect(Collectors.toList());
    }

    // e. Последний элемент коллекции или исключение
    public static <T> T getLastElementOrThrow(Collection<T> collection) {
        return collection.stream()
                .reduce((first, second) -> second)
                .orElseThrow(() -> new NoSuchElementException("Коллекция пуста"));
    }

    // f. Сумма чётных чисел массива
    public static int sumOfEvenNumbers(int[] numbers) {
        return Arrays.stream(numbers)
                .filter(n -> n % 2 == 0)
                .sum();
    }

    // g. Преобразование строк в Map (первый символ - ключ, остальные - значение)
    public static Map<Character, String> stringsToMap(List<String> strings) {
        return strings.stream()
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toMap(
                        s -> s.charAt(0),
                        s -> s.substring(1),
                        (existing, replacement) -> existing // при дубликатах ключей берем существующее значение
                ));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ВЫПОЛНЕНИЕ ЗАДАНИЙ ===");

        // Задание 1: Проверка пустой строки
        System.out.println("\n--- Задание 1: Проверка пустой строки ---");

        // a. Проверка на null
        Predicate<String> isNotNull = s -> s != null;
        System.out.println("Проверка на null для 'test': " + isNotNull.test("test"));
        System.out.println("Проверка на null для null: " + isNotNull.test(null));

        // b. Проверка на пустоту
        Predicate<String> isNotEmpty = s -> !s.isEmpty();
        System.out.println("Проверка на пустоту для 'test': " + isNotEmpty.test("test"));
        System.out.println("Проверка на пустоту для '': " + isNotEmpty.test(""));

        // c. Комбинированная проверка
        Predicate<String> isNotNullAndNotEmpty = isNotNull.and(isNotEmpty);
        System.out.println("Комбинированная проверка для 'test': " + isNotNullAndNotEmpty.test("test"));
        System.out.println("Комбинированная проверка для '': " + isNotNullAndNotEmpty.test(""));
        System.out.println("Комбинированная проверка для null: " + isNotNullAndNotEmpty.test(null));

        // Задание 2: Проверка начала и конца строки
        System.out.println("\n--- Задание 2: Проверка строки ---");
        Predicate<String> startsWithJorN = s -> s != null && !s.isEmpty() &&
                (s.startsWith("J") || s.startsWith("N"));
        Predicate<String> endsWithA = s -> s != null && !s.isEmpty() && s.endsWith("A");
        Predicate<String> combinedCheck = startsWithJorN.and(endsWithA);

        System.out.println("Введите строку для проверки (начинается с J/N, заканчивается A):");
        String inputString = scanner.nextLine();
        System.out.println("Результат проверки: " + combinedCheck.test(inputString));

        // Задание 3: Consumer для HeavyBox
        System.out.println("\n--- Задание 3: Обработка HeavyBox ---");
        Consumer<HeavyBox> shipBox = box ->
                System.out.println("Отгрузили ящик с весом " + box.getWeight());
        Consumer<HeavyBox> sendBox = box ->
                System.out.println("Отправляем ящик с весом " + box.getWeight());

        Consumer<HeavyBox> combinedAction = shipBox.andThen(sendBox);

        System.out.println("Введите вес ящика:");
        double weight = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        HeavyBox box = new HeavyBox(weight);
        combinedAction.accept(box);

        // Задание 4: Function для определения знака числа
        System.out.println("\n--- Задание 4: Определение знака числа ---");
        Function<Integer, String> checkNumber = n -> {
            if (n > 0) return "Положительное число";
            else if (n < 0) return "Отрицательное число";
            else return "Ноль";
        };

        System.out.println("Введите число:");
        int number = scanner.nextInt();
        scanner.nextLine(); // consume newline
        System.out.println("Результат: " + checkNumber.apply(number));

        // Задание 5: Supplier для случайного числа
        System.out.println("\n--- Задание 5: Генерация случайного числа ---");
        Supplier<Integer> randomSupplier = () -> new Random().nextInt(11);
        System.out.println("Случайное число от 0 до 10: " + randomSupplier.get());

        // Задание 6: Stream API методы
        System.out.println("\n--- Задание 6: Stream API методы ---");

        // a. Среднее значение с вводом пользователя
        System.out.println("=== Метод a: Среднее значение списка ===");
        System.out.println("Введите целые числа через пробел:");
        String numbersInput = scanner.nextLine();
        List<Integer> numbers = Arrays.stream(numbersInput.split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        System.out.println("Среднее " + numbers + ": " + averageOfList(numbers));

        // b. Строки с префиксом с вводом пользователя
        System.out.println("\n=== Метод b: Строки с префиксом ===");
        System.out.println("Введите строки через запятую:");
        String stringsInput = scanner.nextLine();
        List<String> strings = Arrays.stream(stringsInput.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
        System.out.println("С префиксом: " + toUpperCaseWithPrefix(strings));

        // c. Квадраты уникальных с вводом пользователя
        System.out.println("\n=== Метод c: Квадраты уникальных элементов ===");
        System.out.println("Введите целые числа через пробел (можно с дубликатами):");
        String uniqueInput = scanner.nextLine();
        List<Integer> numbersWithDuplicates = Arrays.stream(uniqueInput.split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        System.out.println("Квадраты уникальных: " + squaresOfUniqueElements(numbersWithDuplicates));

        // d. Фильтрация и сортировка с вводом пользователя
        System.out.println("\n=== Метод d: Фильтрация по первой букве ===");
        System.out.println("Введите строки через запятую:");
        String filterInput = scanner.nextLine();
        System.out.println("Введите букву для фильтрации:");
        char letter = scanner.nextLine().charAt(0);
        Collection<String> stringCollection = Arrays.stream(filterInput.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
        System.out.println("С буквы '" + letter + "': " + filterAndSort(stringCollection, letter));

        // e. Последний элемент с вводом пользователя
        System.out.println("\n=== Метод e: Последний элемент ===");
        System.out.println("Введите элементы списка через запятую:");
        String lastElementInput = scanner.nextLine();
        List<String> lastElementList = Arrays.stream(lastElementInput.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
        try {
            System.out.println("Последний элемент: " + getLastElementOrThrow(lastElementList));
        } catch (NoSuchElementException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // f. Сумма чётных с вводом пользователя
        System.out.println("\n=== Метод f: Сумма чётных чисел ===");
        System.out.println("Введите целые числа через пробел:");
        String evenInput = scanner.nextLine();
        int[] array = Arrays.stream(evenInput.split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();
        System.out.println("Сумма чётных: " + sumOfEvenNumbers(array));

        // g. Строки в Map с вводом пользователя
        System.out.println("\n=== Метод g: Строки в Map ===");
        System.out.println("Введите строки через запятую (первый символ будет ключом):");
        String mapInput = scanner.nextLine();
        List<String> mapStrings = Arrays.stream(mapInput.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
        System.out.println("Строки в Map: " + stringsToMap(mapStrings));

        // Задание 7: Поиск самого молодого клиента с мобильным телефоном
        System.out.println("\n--- Задание 7: Клиенты и телефоны ---");

        // Ввод данных клиентов от пользователя
        System.out.println("Сколько клиентов вы хотите добавить?");
        int clientCount = scanner.nextInt();
        scanner.nextLine(); // consume newline

        List<Client> clients = new ArrayList<>();
        for (int i = 0; i < clientCount; i++) {
            System.out.println("\nКлиент " + (i + 1) + ":");
            System.out.print("Имя: ");
            String name = scanner.nextLine();

            System.out.print("Возраст: ");
            int age = scanner.nextInt();
            scanner.nextLine(); // consume newline

            System.out.print("Сколько телефонов у клиента? ");
            int phoneCount = scanner.nextInt();
            scanner.nextLine(); // consume newline

            List<Phone> phones = new ArrayList<>();
            for (int j = 0; j < phoneCount; j++) {
                System.out.println("Телефон " + (j + 1) + ":");
                System.out.print("Номер: ");
                String phoneNumber = scanner.nextLine();

                System.out.print("Тип (мобильный/стационарный): ");
                String phoneType = scanner.nextLine();

                phones.add(new Phone(phoneNumber, phoneType));
            }

            clients.add(new Client(name, age, phones));
        }

        // Поиск самого молодого клиента с мобильным телефоном
        Optional<Client> youngestClientWithMobile = clients.stream()
                .filter(client -> client.getPhones().stream()
                        .anyMatch(phone -> "мобильный".equals(phone.getType())))
                .min(Comparator.comparingInt(Client::getAge));

        if (youngestClientWithMobile.isPresent()) {
            System.out.println("\nСамый молодой клиент с мобильным телефоном: " + youngestClientWithMobile.get());
        } else {
            System.out.println("\nКлиенты с мобильными телефонами не найдены");
        }

        // Задание 8: Работа со студентами
        System.out.println("\n--- Задание 8: Студенты ---");

        // Ввод данных студентов от пользователя
        System.out.println("Сколько студентов вы хотите добавить?");
        int studentCount = scanner.nextInt();
        scanner.nextLine(); // consume newline

        Student[] students = new Student[studentCount];
        for (int i = 0; i < studentCount; i++) {
            System.out.println("\nСтудент " + (i + 1) + ":");

            System.out.print("Фамилия: ");
            String lastName = scanner.nextLine();

            System.out.print("Имя: ");
            String firstName = scanner.nextLine();

            System.out.print("Отчество: ");
            String middleName = scanner.nextLine();

            System.out.print("Год рождения: ");
            int year = scanner.nextInt();

            System.out.print("Месяц рождения (1-12): ");
            int month = scanner.nextInt();

            System.out.print("День рождения: ");
            int day = scanner.nextInt();
            scanner.nextLine(); // consume newline

            LocalDate birthDate = LocalDate.of(year, month, day);

            System.out.print("Факультет: ");
            String faculty = scanner.nextLine();

            System.out.print("Курс: ");
            int course = scanner.nextInt();
            scanner.nextLine(); // consume newline

            students[i] = new Student(lastName, firstName, middleName, birthDate, faculty, course);
        }

        System.out.println("\nВсе студенты:");
        Arrays.stream(students).forEach(System.out::println);

        // a. Список студентов заданного факультета
        System.out.println("\nВведите факультет для фильтрации:");
        String facultyFilter = scanner.nextLine();

        // Способ 1: Циклы и условия
        System.out.println("\nСпособ 1 (циклы):");
        for (Student student : students) {
            if (student.getFaculty().equals(facultyFilter)) {
                System.out.println(student);
            }
        }

        // Способ 2: Методы коллекций
        System.out.println("\nСпособ 2 (методы коллекций):");
        List<Student> studentList = new ArrayList<>(Arrays.asList(students));
        studentList.removeIf(s -> !s.getFaculty().equals(facultyFilter));
        studentList.forEach(System.out::println);

        // Способ 3: Stream API
        System.out.println("\nСпособ 3 (Stream API):");
        Arrays.stream(students)
                .filter(s -> s.getFaculty().equals(facultyFilter))
                .forEach(System.out::println);

        // b. Списки студентов по факультетам и курсам
        System.out.println("\n--- Студенты по факультетам и курсам ---");

        // Stream API способ
        Map<String, Map<Integer, List<Student>>> byFacultyAndCourse = Arrays.stream(students)
                .collect(Collectors.groupingBy(
                        Student::getFaculty,
                        Collectors.groupingBy(Student::getCourse)
                ));

        byFacultyAndCourse.forEach((faculty, byCourse) -> {
            System.out.println("Факультет: " + faculty);
            byCourse.forEach((course, facultyStudents) -> {
                System.out.println("  Курс " + course + ": " + facultyStudents.size() + " студентов");
                facultyStudents.forEach(student -> System.out.println("    - " + student.getLastName() + " " + student.getFirstName()));
            });
        });

        // c. Список студентов, родившихся после заданного года
        System.out.println("\nВведите год для фильтрации студентов:");
        int yearFilter = scanner.nextInt();

        System.out.println("Студенты, родившиеся после " + yearFilter + " года:");

        // Способ 1: Циклы и условия
        System.out.println("\nСпособ 1 (циклы):");
        for (Student student : students) {
            if (student.getBirthDate().getYear() > yearFilter) {
                System.out.println(student);
            }
        }

        // Способ 3: Stream API
        System.out.println("\nСпособ 3 (Stream API):");
        Arrays.stream(students)
                .filter(s -> s.getBirthDate().getYear() > yearFilter)
                .forEach(System.out::println);

        scanner.close();
        System.out.println("\n=== ВСЕ ЗАДАНИЯ ВЫПОЛНЕНЫ ===");
    }
}