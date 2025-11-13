package visitors;

import core.Programmer;
import core.TeamLead;

public class BonusVisitor implements IEmployeeVisitor {
    private static int baseBonusKZT = 150000;
    private static int experienceMultiplier = 8000;
    private static int codeMultiplier = 2;
    private static int projectMultiplier = 50000;

    @Override
    public int visitProgrammer(Programmer programmer) {
        int bonus = baseBonusKZT
                + experienceMultiplier * programmer.getYearsOfExperience()
                + codeMultiplier * programmer.getLinesOfCode();
        System.out.printf("Bonus for programmer %s: %d KZT%n", programmer.getName(), bonus);
        return bonus;
    }

    @Override
    public int visitTeamLead(TeamLead teamLead) {
        int bonus = baseBonusKZT
                + experienceMultiplier * teamLead.getYearsOfExperience()
                + projectMultiplier * teamLead.getProjectsManaged();
        System.out.printf("Bonus for team lead %s: %d KZT%n", teamLead.getName(), bonus);
        return bonus;
    }

    public static int getBaseBonusKZT() {
        return baseBonusKZT;
    }

    public static void setBaseBonusKZT(int baseBonusKZT) {
        BonusVisitor.baseBonusKZT = baseBonusKZT;
    }

    public static int getExperienceMultiplier() {
        return experienceMultiplier;
    }

    public static void setExperienceMultiplier(int experienceMultiplier) {
        BonusVisitor.experienceMultiplier = experienceMultiplier;
    }

    public static int getCodeMultiplier() {
        return codeMultiplier;
    }

    public static void setCodeMultiplier(int codeMultiplier) {
        BonusVisitor.codeMultiplier = codeMultiplier;
    }

    public static int getProjectMultiplier() {
        return projectMultiplier;
    }

    public static void setProjectMultiplier(int projectMultiplier) {
        BonusVisitor.projectMultiplier = projectMultiplier;
    }
}
