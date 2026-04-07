package solidgrasp;

public class TeamLeader extends TeamMember {
    private TeamLeader teamLeaderInstance;

    private TeamLeader(String name, String emailAddress) {
        super(name, emailAddress, null);
    }

    public TeamLeader getInstance() {
        if (teamLeaderInstance == null) {
            teamLeaderInstance = new TeamLeader("Leader_Name", "Leader_email_address");
        }
        return teamLeaderInstance;
    }

    public void assignTask(TeamMember member, Task task) {
        member.addTask(task);
    }

    public void addTaskToProject(Task task) {
        getProject().addTask(task);
    }

    public void removeTaskFromProject(Task task) {
        getProject().removeTask(task);
    }

}
