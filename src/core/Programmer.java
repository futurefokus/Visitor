package core;

import visitors.IEmployeeVisitor;

public class Programmer extends Person implements IEmployee {
    private int linesOfCode;

    public Programmer(String name, int age, int yearsOfExperience, int linesOfCode) {
        super(name, age, yearsOfExperience);
        this.linesOfCode = linesOfCode;
    }

    public int getLinesOfCode() {
        return linesOfCode;
    }

    public void setLinesOfCode(int linesOfCode) {
        if (linesOfCode < 0)
            throw new IllegalArgumentException("Lines of code cannot be negative.");
        this.linesOfCode = linesOfCode;
    }

    @Override
    public int accept(IEmployeeVisitor visitor) {
        return visitor.visitProgrammer(this);
    }
}
