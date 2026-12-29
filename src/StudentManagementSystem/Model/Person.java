package StudentManagementSystem.Model;

import javax.management.relation.Role;

//Creating abstract person class as It is used as for parent class for this project
public abstract class Person {
    private String name;
    private int age;

    protected Person(String name, int age) {
        setName(name);
        setAge(age);
    }

    //Used the setters for adding name and age through constructor
    public void setName(String name) {
        //If name is blank
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name shouldn't be blank!");
        }

        this.name = name.strip();
    }

    public void setAge(int age) {
        //if age is less than 0
        if(age <= 0) {
            throw new IllegalArgumentException("Age must be greater than 0");
        }
        this.age = age;
    }

    //Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    //Creating abstract method for role to display the role based on user or person using it
    public abstract String role();

    //using runtime polymorphism(override)
    @Override
    public String toString() {
        return "Role: " + role() +
                "\nName: " + name +
                "\nAge: " + age;
    }


}
