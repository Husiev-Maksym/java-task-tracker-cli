public class Task {
    private int id;
    private String title;
    private boolean completed;

    public Task(int id, String title, boolean completed) {
        this.id = id;
        this.title = title;
        this.completed = completed;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    // Формат для сохранения в файл: id|completed|title
    public String toFileString() {
        return id + "|" + completed + "|" + title;
    }

    // Восстановление задачи из строки файла
    public static Task fromFileString(String line) {
        String[] parts = line.split("\\|", 3);
        int id = Integer.parseInt(parts[0]);
        boolean completed = Boolean.parseBoolean(parts[1]);
        String title = parts[2];
        return new Task(id, title, completed);
    }

    @Override
    public String toString() {
        String status = completed ? "[X]" : "[ ]";
        return id + ". " + status + " " + title;
    }
}
