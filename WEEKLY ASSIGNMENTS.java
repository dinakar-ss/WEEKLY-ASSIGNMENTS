LEVEL-01:

1.
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static void ageCheck() {
        int age[] = new int[10];

        System.out.println("Enter ages of 10 students:");
        for (int i = 0; i < 10; i++) {
            age[i] = sc.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            if (age[i] < 0)
                System.out.println("Invalid age");
            else if (age[i] >= 18)
                System.out.println("Eligible to vote");
            else
                System.out.println("Cannot vote");
        }
    }

    2. 
     static void numberCheck() {
        int arr[] = new int[5];

        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            if (arr[i] > 0)
                System.out.println(arr[i] + " Positive");
            else if (arr[i] < 0)
                System.out.println(arr[i] + " Negative");
            else
                System.out.println(arr[i] + " Zero");
        }

        if (arr[0] > arr[4])
            System.out.println("First is greater");
        else if (arr[0] < arr[4])
            System.out.println("Last is greater");
        else
            System.out.println("Equal");
    }

    3.
     static void multiplicationTable() {
        int num;
        int table[] = new int[10];

        System.out.print("Enter number: ");
        num = sc.nextInt();

        for (int i = 0; i < 10; i++) {
            table[i] = num * (i + 1);
        }

        for (int i = 0; i < 10; i++) {
            System.out.println(num + " x " + (i + 1) + " = " + table[i]);
        }
    }

    4. 

    static void sumValues() {
        double arr[] = new double[10];
        double sum = 0, val;
        int i = 0;

        while (true) {
            System.out.print("Enter value: ");
            val = sc.nextDouble();

            if (val <= 0)
                break;

            if (i < 10) {
                arr[i++] = val;
                sum += val;
            }
        }

        System.out.println("Total sum = " + sum);
    }

    LEVEL-02:
    1.
    static void employeeBonus() {
        double salary[] = new double[10];
        double years[] = new double[10];
        double bonus, totalBonus = 0, totalOld = 0, totalNew = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Enter salary and years: ");
            salary[i] = sc.nextDouble();
            years[i] = sc.nextDouble();

            if (salary[i] < 0 || years[i] < 0) {
                System.out.println("Invalid! Re-enter");
                i--;
            }
        }

        for (int i = 0; i < 10; i++) {
            if (years[i] > 5)
                bonus = salary[i] * 0.05;
            else
                bonus = salary[i] * 0.02;

            totalBonus += bonus;
            totalOld += salary[i];
            totalNew += salary[i] + bonus;
        }

        System.out.println("Total Bonus = " + totalBonus);
        System.out.println("Total Old Salary = " + totalOld);
        System.out.println("Total New Salary = " + totalNew);
    }

    2.

    static void youngestTallest() {
        int age[] = new int[3];
        int height[] = new int[3];

        System.out.println("Enter ages:");
        for (int i = 0; i < 3; i++)
            age[i] = sc.nextInt();

        System.out.println("Enter heights:");
        for (int i = 0; i < 3; i++)
            height[i] = sc.nextInt();

        int youngest = age[0];
        int tallest = height[0];

        for (int i = 1; i < 3; i++) {
            if (age[i] < youngest)
                youngest = age[i];

            if (height[i] > tallest)
                tallest = height[i];
        }

        System.out.println("Youngest = " + youngest);
        System.out.println("Tallest = " + tallest);
    }

     3.

    static void largestDigits() {
        int num, digit;
        int largest = -1, second = -1;

        System.out.print("Enter number: ");
        num = sc.nextInt();

        while (num != 0) {
            digit = num % 10;

            if (digit > largest) {
                second = largest;
                largest = digit;
            } else if (digit > second && digit != largest) {
                second = digit;
            }

            num /= 10;
        }

        System.out.println("Largest = " + largest);
        System.out.println("Second Largest = " + second);
    }

     LEVEL :03 

    1. 

    static void digitFrequency() {
        int num, digit;
        int freq[] = new int[10];

        System.out.print("Enter number: ");
        num = sc.nextInt();

        while (num != 0) {
            digit = num % 10;
            freq[digit]++;
            num /= 10;
        }

        for (int i = 0; i < 10; i++) {
            if (freq[i] > 0)
                System.out.println(i + " occurs " + freq[i] + " times");
        }
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Age Eligibility");
            System.out.println("2. Number Check");
            System.out.println("3. Multiplication Table");
            System.out.println("4. Sum Values");
            System.out.println("5. Employee Bonus");
            System.out.println("6. Youngest & Tallest");
            System.out.println("7. Largest & Second Largest Digit");
            System.out.println("8. Digit Frequency");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: ageCheck(); break;
                case 2: numberCheck(); break;
                case 3: multiplicationTable(); break;
                case 4: sumValues(); break;
                case 5: employeeBonus(); break;
                case 6: youngestTallest(); break;
                case 7: largestDigits(); break;
                case 8: digitFrequency(); break;
                case 0: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }
}