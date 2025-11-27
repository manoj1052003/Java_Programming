package numbers;

public class KrishnamurthiNo {

	static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        int fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    static boolean isKrishnamurthy(int num) {
        int originalNum = num;
        int sumOfFactorials = 0;
        while (num > 0) {
            int digit = num % 10;
            sumOfFactorials += factorial(digit);
            num /= 10;
        }
        return sumOfFactorials == originalNum;
    }

    public static void main(String[] args) {
        int number = 12;
        if (isKrishnamurthy(number)) {
            System.out.println(number + " is a Krishnamurthy number.");
        } else {
            System.out.println(number + " is not a Krishnamurthy number.");
        }
    }
}

