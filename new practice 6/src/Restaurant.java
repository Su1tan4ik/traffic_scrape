public class Restaraunt {
    public boolean serveClient(CanHavePizza eater){
        System.out.println("Preparing Pizza for the client");
        eater.eatPizza();
        if(eater instanceof Person){
            System.out.println("Processing payment from person");
        }else{
            System.out.println("Animals dont have money");
        }
        return true;
    }
    public static void main(String[] args){
        Rest
    }
}
