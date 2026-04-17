public class Example1_3step {
    public static void main(String[] args)
    {
        int     denominator, numerator, ratio;


        numerator   = 5;
        denominator = 0;
        try{
            ratio = numerator / denominator;

        }catch(ArithmeticException e){
            //empty
        }
        //System.out.println("The answer is: "+ratio);

        System.out.println("Done."); // Don't move this line
    }
}
