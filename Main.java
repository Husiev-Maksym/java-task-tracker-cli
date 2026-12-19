import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "tasks.txt";
    private static final List<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {
        loadTasks();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Task Tracker CLI ===");
            System.out.println("1. Показати всі задачі");
            System.out.println("2. Додати нову задачу");
            System.out.println("3. Позначити задачу виконаною");
            System.out.println("4. Видалити задачу");
            System.out.println("0. Вихід");
            System.out.print("Оберіть дію: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    listTasks();
                    break;
                case "2":
                    System.out.print("Введіть назву задачі: ");
                    String title = scanner.nextLine().trim();
                    if (!title.isEmpty()) {
                        addTask(title);
                    }
                    break;
                case "3":
                    System.out.print("Введіть ID виконаної задачі: ");
                    completeTask(parseId(scanner.nextLine()));
                    break;
                case "4":
                    System.out.print("Введіть ID задачі для видалення: ");
                    deleteTask(parseId(scanner.nextLine()));
                    break;
                case "0":
                    System.out.println("Роботу завершено.");
                    return;
                default:
                    System.out.println("Невідома команда. Спробуйте ще раз.");
            }
        }
    }

    private static void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Список задач порожній.");
            return;
        }
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private static void addTask(String title) {
        int nextId = tasks.isEmpty() ? 1 : tasks.get(tasks.size() - 1).getId() + 1;
        tasks.add(new Task(nextId, title, false));
        saveTasks();
        System.out.println("Задачу додано.");
    }

    private static void completeTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setCompleted(true);
                saveTasks();
                System.out.println("Статус оновлено.");
                return;
            }
        }
        System.out.println("Задачу з таким ID не знайдено.");
    }

    private static void deleteTask(int id) {
        boolean removed = tasks.removeIf(task -> task.getId() == id);
        if (removed) {
            saveTasks();
            System.out.println("Задачу видалено.");
        } else {
            System.out.println("Задачу з таким ID не знайдено.");
        }
    }

    private static int parseId(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void saveTasks() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task task : tasks) {
                writer.write(task.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Помилка збереження файлу: " + e.getMessage());
        }
    }

    private static void loadTasks() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    tasks.add(Task.fromFileString(line));
                }
            }
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }
}
