package lab1;
public class Data {
    private double max;
    private double sum;
    private int count;

    public Data(){
        max = Double.NEGATIVE_INFINITY;
        count = 0;
        sum = 0;
    }
    public void adding(double value){
        sum += value;
        count++;
        if(value > max){
            max = value;
        }
    }
    public double average(){
        if(count == 0){
            return 0;
        }
        return sum/count;
    }
    public double getMax(){
        if(count == 0){
            return 0;
        }
        return max;
    }


}
