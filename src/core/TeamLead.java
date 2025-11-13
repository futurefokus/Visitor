package core;

import visitors.IEmployeeVisitor;

public class TeamLead extends Person implements IEmployee {
    private int projectsManaged;

    public TeamLead(String name, int age, int yearsOfExperience, int projectsManaged) {
        super(name, age, yearsOfExperience);
        this.projectsManaged = projectsManaged;
    }

    public int getProjectsManaged() {
        return projectsManaged;
    }

    public void setProjectsManaged(int projectsManaged) {
        if (projectsManaged < 0)
            throw new IllegalArgumentException("Projects managed cannot be negative.");
        this.projectsManaged = projectsManaged;
    }

    @Override
    public int accept(IEmployeeVisitor visitor) {
        return visitor.visitTeamLead(this);
    }
}
