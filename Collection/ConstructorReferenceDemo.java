package Collection;
interface PrimeChecker {
    PrimeTest check(int n);
}
class PrimeTest {
    PrimeTest(int n) {
        if (isPrime(n)) {
            System.out.println(n + " is Prime");
        } else {
            System.out.println(n + " is Not Prime");
        }
    }
    private boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) return false;
        return true;
    }
}
public class ConstructorReferenceDemo {
    public static void main(String[] args) {
        PrimeChecker checker = PrimeTest::new;
        checker.check(17);
        checker.check(20);
    }
}