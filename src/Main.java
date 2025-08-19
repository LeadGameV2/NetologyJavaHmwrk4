public class Main {
    public static void main(String[] args) {

        BmiCalculationService bmiService = new BmiCalculationService();
        double weight = 120;
        double height = 2.1;

        int bmIndex = bmiService.calculate(weight, height);

        System.out.println("Вес:" + weight + "кг.");
        System.out.println("Рост: " + height + "м.");
        System.out.println("Индекс: " + bmIndex);
    }
}

