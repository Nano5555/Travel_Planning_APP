package solidgrasp;

import java.util.List;

public class Project {
    private String name;
    private String description;
    private String startDate;
    private String endDate;
    private final List<Task> task;

    public Project(String name, String description, String startDate, String endDate, List<Task> task) {
        this.name = name;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.task = task;
    }

    public void addTask(Task task) {
        this.task.add(task);
    }

    public void removeTask(Task task) {
        this.task.remove(task);
    }

    public List<Task> getTasks() {
        return task;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
}
