import java.util.Scanner;

public class Numberutility {

    Scanner s = new Scanner(System.in);

    void prime() {

        System.out.println("\n----- Prime Number -----");
        System.out.print("Enter number: ");

        int n = s.nextInt();
        boolean prime = true;

        if (n <= 1) {
            prime = false;
        } else {

            for (int i = 2; i < n; i++) {

                if (n % i == 0) {
                    prime = false;
                    break;
                }
            }
        }

        if (prime) {
            System.out.println("Result: " + n + " is a Prime Number");
        } else {
            System.out.println("Result: " + n + " is Not a Prime Number");
        }
    }


    void palindrome() {

        System.out.println("\n----- Palindrome -----");
        System.out.print("Enter number: ");

        int num = s.nextInt();

        int original = num;
        int reverse = 0;

        while (num > 0) {

            int digit = num % 10;

            reverse = reverse * 10 + digit;

            num = num / 10;
        }

        if (original == reverse) {
            System.out.println("Result: " + original + " is a Palindrome");
        } else {
            System.out.println("Result: " + original + " is Not a Palindrome");
        }
    }


    void factorial() {

        System.out.println("\n----- Factorial -----");
        System.out.print("Enter number: ");

        int num = s.nextInt();

        int factorial = 1;

        for (int i = 1; i <= num; i++) {

            factorial = factorial * i;
        }

        System.out.println("Factorial of " + num + " = " + factorial);
    }


    void fibonacci() {

        System.out.println("\n----- Fibonacci Series -----");
        System.out.print("Enter number of terms: ");

        int n = s.nextInt();

        int first = 0;
        int second = 1;

        System.out.println("Fibonacci Series:");

        for (int i = 1; i <= n; i++) {

            System.out.print(first + " ");

            int next = first + second;

            first = second;
            second = next;
        }

        System.out.println();
    }


    void reverse() {

        System.out.println("\n----- Reverse Number -----");
        System.out.print("Enter number: ");

        int n = s.nextInt();

        int reverse = 0;

        while (n > 0) {

            int digit = n % 10;

            reverse = reverse * 10 + digit;

            n = n / 10;
        }

        System.out.println("Reverse = " + reverse);
    }


    void sum() {

        System.out.println("\n----- Sum of Digits -----");
        System.out.print("Enter number: ");

        int num = s.nextInt();

        int sum = 0;

        while (num > 0) {

            int digit = num % 10;

            sum = sum + digit;

            num = num / 10;
        }

        System.out.println("Sum of digits = " + sum);
    }


    public static void main(String[] args) {

        Numberutility n = new Numberutility();

        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println("       NUMBER UTILITY MENU");
            System.out.println("================================");

            System.out.println("1. Prime Number");
            System.out.println("2. Palindrome");
            System.out.println("3. Factorial");
            System.out.println("4. Fibonacci Series");
            System.out.println("5. Reverse Number");
            System.out.println("6. Sum of Digits");
            System.out.println("7. Exit");

            System.out.println("================================");
            System.out.print("Enter your choice: ");

            choice = n.s.nextInt();

            switch (choice) {

                case 1:
                    n.prime();
                    break;

                case 2:
                    n.palindrome();
                    break;

                case 3:
                    n.factorial();
                    break;

                case 4:
                    n.fibonacci();
                    break;

                case 5:
                    n.reverse();
                    break;

                case 6:
                    n.sum();
                    break;

                case 7:
                    System.out.println("\nThank you for using Number Utility!");
                    break;

                default:
                    System.out.println("\nInvalid choice! Please enter 1-7.");
            }

        } while (choice != 7);

        n.s.close();
    }
}