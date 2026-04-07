package solidgrasp;

import java.util.List;

public abstract class TeamMember {
    private String name;
    private String emailAddress;
    private Project project;
    private List<Task> tasks;

    protected TeamMember(String name, String emailAddress, List<Task> tasks) {
        this.name = name;
        this.emailAddress = emailAddress;
        this.tasks = tasks;
    }

    public List<Task> getTasks() {
        return tasks;
    }
    
    public void joinProject(Project project) {
        this.project = project;
    }

    public void leaveProject() {
        this.project = null;
    }
    
    public Project getProject() {
        return project;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void removeTask(Task task) {
        tasks.remove(task);
    }
}