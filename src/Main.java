public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();
        System.out.println("индекс массы тела = " + service.calculate(98, 1.87));
    }
}