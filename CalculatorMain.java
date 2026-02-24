
public class CalculatorMain {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        int a = 10;
        int b = 20;

        System.out.println("Adding: " + a + " + " + b + " = " + calculator.add(a,b));
        System.out.println("Subtracting: " + a + " - " + b + " = " + calculator.sub(a,b));
    }
}