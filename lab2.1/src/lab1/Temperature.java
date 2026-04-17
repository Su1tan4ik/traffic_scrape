package lab1;
public class Temperature {
    private double temperature;
    private char unit;

    public Temperature(){
        this.unit = 'C';
        this.temperature = 0;
    }
    public Temperature(double temperature){
        this.temperature = temperature;
        this.unit = 'C';
    }
    public Temperature(double temperature, char unit){
        this.temperature = temperature;
        this.unit = unit;
    }
    public double getCelsius() {
        if (unit == 'F') {
            return (5.0 / 9.0) * (temperature - 32);
        }
        return temperature;
    }


    public double getFahrenheit() {
        if (unit == 'C') {
            return (9.0 / 5.0) * temperature + 32;
        }
        return temperature;
    }


    public char getScale() {
        return unit;
    }
    public void setTemperatureValue(double temperatureValue) {
        this.temperature = temperatureValue;
    }


    public void setScale(char scale) {
        if (scale == 'C' || scale == 'F') {
            this.unit = scale;
        } else {
            throw new IllegalArgumentException("Scale must be 'C' or 'F'");
        }
    }


    public void setTemperature(double temperatureValue, char scale) {
        setTemperatureValue(temperatureValue);
        setScale(scale);
    }
}
