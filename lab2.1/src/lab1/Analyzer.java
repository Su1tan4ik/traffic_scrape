package lab1;

import java.util.*;
public class Analyzer {
    public static void main (String[] args){
        Data data1 = new Data();
        while(true){
            System.out.print("Enter number (Q to quit): ");
            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();
            if(input.equals("Q")){
                break;
            }
            try{
                double value = Double.parseDouble(input);
                data1.adding(value);
            }catch (NumberFormatException e){
                System.out.println("Invalid input");
            }
        }
        System.out.println("Average: " + data1.average());
        System.out.println("Maximum: " + data1.getMax());
    }

}
