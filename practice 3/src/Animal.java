public class Animal {
    private String name;
    private int age;
    public Animal(String name,int age){
        this.name = name;
        this.age = age;
    }
    public void makeSound(){
        System.out.println("Animal does not make sound")
    }
    public void makeSound(String sound){
        System.out.println("Animal makes sond " + sound);
    }
}
