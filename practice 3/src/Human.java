public class Human extends Animal{
    private String language;
    public Human(String name,int age,String language){
        super(name,age);
        this.language = language;
    }
    public void makeSound(){
        System.out.println(name + " makes sound " + language);
    }
    public void makeSound(String music,int age){
        System.out.println(name + "was singing " + sound + " at age " + age);
    }
    public void hello(){
        super.makeSound();

    }
}
