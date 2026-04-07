package solidgrasp;

import java.util.List;

public class FrontEndDeveloper extends TeamMember implements Developer {
    private String frontEndSkill;

    public FrontEndDeveloper(String name, String emailAddress, List<Task> tasks, String frontEndSkill) {
        super(name, emailAddress, tasks);
        this.frontEndSkill = frontEndSkill;
    }

    @Override
    public void workOnCodingTask(Task task) {
        //do something with front end task
    }

    public String getFrontEndSkill() {
        return  frontEndSkill;
    }

    public void setFrontEndSkill(String frontEndSkill) {
        this.frontEndSkill = frontEndSkill;
    }
}