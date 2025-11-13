import core.*;
import visitors.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<IEmployee> employees = new ArrayList<>();

        Programmer p1 = new Programmer("Dias", 25, 3, 4000);
        Programmer p2 = new Programmer("Arman", 27, 5, 6500);
        TeamLead lead = new TeamLead("Aruzhan", 30, 7, 4);

        employees.add(p1);
        employees.add(p2);
        employees.add(lead);

        IEmployeeVisitor bonusCalculator = new BonusVisitor();

        int totalBonuses = 0;
        for (IEmployee employee : employees) {
            totalBonuses += employee.accept(bonusCalculator);
        }

        System.out.printf("Total bonuses for the startup: %d KZT%n", totalBonuses);
    }
}
