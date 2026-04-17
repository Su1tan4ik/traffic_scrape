
package problem6;

import java.io.Serializable;

public abstract class Animal implements Ownable, Serializable {
    private String name;
    private int age;
    private Person owner; // Added owner for Ownable interface implementation

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract String getSound(); // Corrected getSount() to getSound()

    public String toString() {
        return name + " (" + getClass().getSimpleName() + ")";
    }

    // Implement methods from Ownable interface
    @Override
    public Person getOwner() {
        return owner;
    }

    @Override
    public void setOwner(Person owner) {
        this.owner = owner;
    }
}
