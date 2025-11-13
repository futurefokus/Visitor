package visitors;

import core.Programmer;
import core.TeamLead;

public interface IEmployeeVisitor {
    int visitProgrammer(Programmer programmer);
    int visitTeamLead(TeamLead teamLead);
}
