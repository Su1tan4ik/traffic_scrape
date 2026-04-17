public class Example14Step {
    public static void main(String[] args)
    {
        int     denominator, numerator, ratio;


        numerator   = 5;
        denominator = 0;

        try{
            ratio = numerator / denominator;
            System.out.println("The answer is: "+ratio);
        }catch(ArithmeticException e){
            //empty
            System.out.println("Divide by 0.");
        }


        System.out.println("Done."); // Don't move this line
    }
}
