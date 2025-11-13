package core;

public abstract class Person {
    private String name;
    private int age;
    private int yearsOfExperience;

    public Person(String name, int age, int yearsOfExperience) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Invalid name.");
        if (age < 18 || age > 100)
            throw new IllegalArgumentException("Invalid age.");

        this.name = name;
        this.age = age;
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Invalid name.");
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 18 || age > 100)
            throw new IllegalArgumentException("Invalid age.");
        this.age = age;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience < 0)
            throw new IllegalArgumentException("Experience cannot be negative.");
        this.yearsOfExperience = yearsOfExperience;
    }
}
