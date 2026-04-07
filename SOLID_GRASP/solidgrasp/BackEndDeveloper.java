package solidgrasp;

import java.util.List;

public class BackEndDeveloper extends TeamMember implements Developer {
    private String backEndSkill;

    public BackEndDeveloper(String name, String emailAddress, List<Task> tasks, String backEndSkill) {
        super(name, emailAddress, tasks);
        this.backEndSkill = backEndSkill;
    }

    @Override
    public void workOnCodingTask(Task task) {
        //Do something with back end task.
    }

    public String getBackEndSkill() {
        return backEndSkill;
    }

    public void setBackEndSkill(String backEndSkill) {
        this.backEndSkill = backEndSkill;
    }
}
