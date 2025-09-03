import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Java For Loop Assignments ===\n");

        naturalNumbers(10);
        evenNumbers();
        oddNumbers();
        sumEvenNumbers(10);
        sumOddNumbers(10);
        multiplicationTable(5);
        countDigits(12345);
        sumDigits(1234);
        reverseNaturalNumbers(10);
        checkPrime(29);
        printPrimes(50);
        sumPrimes(50);
        checkArmstrong(153);
        printArmstrong(1000);
        checkPerfect(28);
        printPerfect(500);
        checkStrong(145);
        printStrong(500);
        swapFirstLastDigit(1234);
        swapUsingThirdVariable(10, 20);
        swapWithoutThirdVariable(30, 40);
        powerWithoutPow(2, 5);
        powerWithoutPow2(3, 4);
        powerWithPow(2, 6);
        checkPalindrome(121);
        fibonacci(10);
        fibonacciRecursion(10);
        digitFrequency(112233);
        printASCII();
        printAlphabets();
        printUppercase();
        printLowercase();
        printFactors(36);
        findGCD(36, 60);
        findLCM(12, 15);
        primeFactors(84);

        System.out.println("\n=== End of Assignments ===");
        sc.close();
    }

    // 1. Natural Numbers
    static void naturalNumbers(int n) {
        System.out.println("Natural Numbers 1 to " + n);
        for (int i = 1; i <= n; i++) System.out.print(i + " ");
        System.out.println("\n");
    }

    // 2. Even Numbers 1-100
    static void evenNumbers() {
        System.out.println("Even Numbers 1 to 100");
        for (int i = 2; i <= 100; i += 2) System.out.print(i + " ");
        System.out.println("\n");
    }

    // 3. Odd Numbers 1-100
    static void oddNumbers() {
        System.out.println("Odd Numbers 1 to 100");
        for (int i = 1; i <= 100; i += 2) System.out.print(i + " ");
        System.out.println("\n");
    }

    // 4. Sum Even Numbers 1-n
    static void sumEvenNumbers(int n) {
        int sum = 0;
        for (int i = 2; i <= n; i += 2) sum += i;
        System.out.println("Sum of even numbers 1 to " + n + " = " + sum + "\n");
    }

    // 5. Sum Odd Numbers 1-n
    static void sumOddNumbers(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i += 2) sum += i;
        System.out.println("Sum of odd numbers 1 to " + n + " = " + sum + "\n");
    }

    // 6. Multiplication Table
    static void multiplicationTable(int num) {
        System.out.println("Multiplication table of " + num);
        for (int i = 1; i <= 10; i++) System.out.println(num + " x " + i + " = " + (num * i));
        System.out.println();
    }

    // 7. Count Digits
    static void countDigits(int num) {
        int count = 0, n = num;
        for (; n > 0; n /= 10) count++;
        System.out.println("Digits in " + num + " = " + count + "\n");
    }

    // 8. Sum Digits
    static void sumDigits(int num) {
        int sum = 0, n = num;
        for (; n > 0; n /= 10) sum += n % 10;
        System.out.println("Sum of digits of " + num + " = " + sum + "\n");
    }

    // 9. Reverse Natural Numbers
    static void reverseNaturalNumbers(int n) {
        System.out.println("Natural numbers in reverse from " + n);
        for (int i = n; i >= 1; i--) System.out.print(i + " ");
        System.out.println("\n");
    }

    // 10. Prime Check
    static void checkPrime(int num) {
        boolean prime = num > 1;
        for (int i = 2; i <= num / 2; i++) if (num % i == 0) { prime = false; break; }
        System.out.println(num + (prime ? " is Prime\n" : " is Not Prime\n"));
    }

    // 11. Print Primes
    static void printPrimes(int n) {
        System.out.println("Primes up to " + n);
        for (int i = 2; i <= n; i++) {
            boolean prime = true;
            for (int j = 2; j <= i / 2; j++) if (i % j == 0) { prime = false; break; }
            if (prime) System.out.print(i + " ");
        }
        System.out.println("\n");
    }

    // 12. Sum Primes
    static void sumPrimes(int n) {
        int sum = 0;
        for (int i = 2; i <= n; i++) {
            boolean prime = true;
            for (int j = 2; j <= i / 2; j++) if (i % j == 0) { prime = false; break; }
            if (prime) sum += i;
        }
        System.out.println("Sum of primes up to " + n + " = " + sum + "\n");
    }

    // 13. Armstrong Check
    static void checkArmstrong(int num) {
        int sum = 0, n = num, digits = String.valueOf(num).length();
        for (; n > 0; n /= 10) sum += Math.pow(n % 10, digits);
        System.out.println(num + (sum == num ? " is Armstrong\n" : " is Not Armstrong\n"));
    }

    // 14. Armstrong Numbers
    static void printArmstrong(int limit) {
        System.out.println("Armstrong numbers up to " + limit);
        for (int num = 1; num <= limit; num++) {
            int sum = 0, n = num, digits = String.valueOf(num).length();
            for (; n > 0; n /= 10) sum += Math.pow(n % 10, digits);
            if (sum == num) System.out.print(num + " ");
        }
        System.out.println("\n");
    }

    // 15. Perfect Check
    static void checkPerfect(int num) {
        int sum = 0;
        for (int i = 1; i < num; i++) if (num % i == 0) sum += i;
        System.out.println(num + (sum == num ? " is Perfect\n" : " is Not Perfect\n"));
    }

    // 16. Perfect Numbers
    static void printPerfect(int limit) {
        System.out.println("Perfect numbers up to " + limit);
        for (int num = 1; num <= limit; num++) {
            int sum = 0;
            for (int i = 1; i < num; i++) if (num % i == 0) sum += i;
            if (sum == num) System.out.print(num + " ");
        }
        System.out.println("\n");
    }

    // 17. Strong Check
    static void checkStrong(int num) {
        int sum = 0, n = num;
        for (; n > 0; n /= 10) {
            int fact = 1;
            for (int i = 1; i <= n % 10; i++) fact *= i;
            sum += fact;
        }
        System.out.println(num + (sum == num ? " is Strong\n" : " is Not Strong\n"));
    }

    // 18. Strong Numbers
    static void printStrong(int limit) {
        System.out.println("Strong numbers up to " + limit);
        for (int num = 1; num <= limit; num++) {
            int sum = 0, n = num;
            for (; n > 0; n /= 10) {
                int fact = 1;
                for (int i = 1; i <= n % 10; i++) fact *= i;
                sum += fact;
            }
            if (sum == num) System.out.print(num + " ");
        }
        System.out.println("\n");
    }

    // 19. Swap First & Last Digit
    static void swapFirstLastDigit(int num) {
        String s = String.valueOf(num);
        char[] arr = s.toCharArray();
        char temp = arr[0];
        arr[0] = arr[arr.length - 1];
        arr[arr.length - 1] = temp;
        System.out.println("Swap first & last digit of " + num + " = " + new String(arr) + "\n");
    }

    // 20. Swap using 3rd variable
    static void swapUsingThirdVariable(int a, int b) {
        int temp = a; a = b; b = temp;
        System.out.println("Swap with 3rd variable: a=" + a + ", b=" + b + "\n");
    }

    // 21. Swap without 3rd variable
    static void swapWithoutThirdVariable(int a, int b) {
        a = a + b; b = a - b; a = a - b;
        System.out.println("Swap without 3rd variable: a=" + a + ", b=" + b + "\n");
    }

    // 22. Power Without Pow
    static void powerWithoutPow(int base, int exp) {
        int result = 1;
        for (int i = 1; i <= exp; i++) result *= base;
        System.out.println(base + "^" + exp + " = " + result + "\n");
    }

    // 23. Another Power Method
    static void powerWithoutPow2(int base, int exp) {
        powerWithoutPow(base, exp);
    }

    // 24. Power with Math.pow
    static void powerWithPow(int base, int exp) {
        System.out.println(base + "^" + exp + " = " + (int)Math.pow(base, exp) + "\n");
    }

    // 25. Palindrome
    static void checkPalindrome(int num) {
        int rev = 0, n = num;
        for (; n > 0; n /= 10) rev = rev * 10 + n % 10;
        System.out.println(num + (rev == num ? " is Palindrome\n" : " is Not Palindrome\n"));
    }

    // 26. Fibonacci (Loop)
    static void fibonacci(int n) {
        int a = 0, b = 1;
        System.out.println("Fibonacci series up to " + n);
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b; b = next;
        }
        System.out.println("\n");
    }

    // 27. Fibonacci (Recursion)
    static int fibRec(int n) {
        if (n <= 1) return n;
        return fibRec(n - 1) + fibRec(n - 2);
    }
    static void fibonacciRecursion(int n) {
        System.out.println("Fibonacci (Recursion) up to " + n);
        for (int i = 0; i < n; i++) System.out.print(fibRec(i) + " ");
        System.out.println("\n");
    }

    // 28. Digit Frequency
    static void digitFrequency(int num) {
        int[] freq = new int[10];
        for (int n = num; n > 0; n /= 10) freq[n % 10]++;
        System.out.println("Digit frequency in " + num);
        for (int i = 0; i < 10; i++) if (freq[i] > 0) System.out.println(i + " → " + freq[i]);
        System.out.println();
    }

    // 29. ASCII Table
    static void printASCII() {
        System.out.println("ASCII Characters:");
        for (int i = 65; i <= 90; i++) System.out.println(i + " = " + (char)i);
        System.out.println();
    }

    // 30. Alphabets a-z
    static void printAlphabets() {
        System.out.println("a-z:");
        for (char c = 'a'; c <= 'z'; c++) System.out.print(c + " ");
        System.out.println("\n");
    }

    // 31. Uppercase
    static void printUppercase() {
        System.out.println("A-Z:");
        for (char c = 'A'; c <= 'Z'; c++) System.out.print(c + " ");
        System.out.println("\n");
    }

    // 32. Lowercase
    static void printLowercase() {
        System.out.println("Lowercase:");
        for (char c = 'a'; c <= 'z'; c++) System.out.print(c + " ");
        System.out.println("\n");
    }

    // 33. Factors
    static void printFactors(int num) {
        System.out.println("Factors of " + num);
        for (int i = 1; i <= num; i++) if (num % i == 0) System.out.print(i + " ");
        System.out.println("\n");
    }

    // 34. GCD
    static void findGCD(int a, int b) {
        int gcd = 1;
        for (int i = 1; i <= a && i <= b; i++) if (a % i == 0 && b % i == 0) gcd = i;
        System.out.println("GCD of " + a + " and " + b + " = " + gcd + "\n");
    }

    // 35. LCM
    static void findLCM(int a, int b) {
        int lcm = (a * b) / gcd(a, b);
        System.out.println("LCM of " + a + " and " + b + " = " + lcm + "\n");
    }
    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // 36. Prime Factors
    static void primeFactors(int num) {
        System.out.println("Prime factors of " + num);
        for (int i = 2; i <= num; i++) {
            while (num % i == 0) {
                System.out.print(i + " ");
                num /= i;
            }
        }
        System.out.println("\n");
    }
}
