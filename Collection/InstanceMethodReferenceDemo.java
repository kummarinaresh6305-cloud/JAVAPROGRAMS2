package Collection;
interface FactorialFunction {
    int compute(int n);
}
class MathOperations {
    public int factorial(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }
}
public class InstanceMethodReferenceDemo {
    public static void main(String[] args) {
        MathOperations ops = new MathOperations();
        FactorialFunction func = ops::factorial;
        int number = 5;
        System.out.println("Factorial of " + number + " is: " + func.compute(number));
    }
}