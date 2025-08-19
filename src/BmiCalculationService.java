public class BmiCalculationService {
    public int calculate(double weight, double height) {
        return (int)(weight / Math.pow(height,2));
    }
}
