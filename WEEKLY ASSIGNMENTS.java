LEVEL - 01:


1. Check if a number is divisible by 5


import java.util.Scanner;

public class DivisibleBy5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number;
        System.out.print("Enter a number: ");
        number = sc.nextInt();

        if (number % 5 == 0) {
            System.out.println("Is the number " + number + " divisible by 5? Yes");
        } else {
            System.out.println("Is the number " + number + " divisible by 5? No");
        }

        sc.close();
    }
}


2. Check if the first number is the smallest of three numbers


import java.util.Scanner;

public class FirstSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num1, num2, num3;

        System.out.print("Enter number1: ");
        num1 = sc.nextInt();

        System.out.print("Enter number2: ");
        num2 = sc.nextInt();

        System.out.print("Enter number3: ");
        num3 = sc.nextInt();

        if (num1 < num2 && num1 < num3) {
            System.out.println("Is the first number the smallest? Yes");
        } else {
            System.out.println("Is the first number the smallest? No");
        }

        sc.close();
    }
}



3. Check which number is the largest among three numbers



import java.util.Scanner;

public class LargestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num1, num2, num3;

        System.out.print("Enter number1: ");
        num1 = sc.nextInt();

        System.out.print("Enter number2: ");
        num2 = sc.nextInt();

        System.out.print("Enter number3: ");
        num3 = sc.nextInt();

        System.out.println("Is the first number the largest? " + (num1 > num2 && num1 > num3));
        System.out.println("Is the second number the largest? " + (num2 > num1 && num2 > num3));
        System.out.println("Is the third number the largest? " + (num3 > num1 && num3 > num2));

        sc.close();
    }
}



4. Sum of n natural numbers

import java.util.Scanner;

public class SumNaturalNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter a number: ");
        n = sc.nextInt();

        if (n > 0) {
            int sum = n * (n + 1) / 2;
            System.out.println("The sum of " + n + " natural numbers is = " + sum);
        } else {
            System.out.println("The number " + n + " is not a natural number");
        }

        sc.close();
    }
}


LEVEL : 02

1. Print odd and even numbers from 1 to n


import java.util.Scanner;

public class OddEvenNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number;
        System.out.print("Enter a number: ");
        number = sc.nextInt();

        if(number > 0) {
            for(int i = 1; i <= number; i++) {
                if(i % 2 == 0)
                    System.out.println(i + " is Even");
                else
                    System.out.println(i + " is Odd");
            }
        } else {
            System.out.println("Not a natural number");
        }

        sc.close();
    }
}


2. Employee bonus based on years of service


import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salary;
        int years;

        System.out.print("Enter salary: ");
        salary = sc.nextDouble();

        System.out.print("Enter years of service: ");
        years = sc.nextInt();

        if(years > 5) {
            double bonus = salary * 0.05;
     OUTPUT : 

       System.out.println("Bonus amount = " + bonus);
        } else {
            System.out.println("No bonus given");
        }

        sc.close();
    }
}



3. Multiplication table from 6 to 9

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number;
        System.out.print("Enter a number: ");
        number = sc.nextInt();

        for(int i = 6; i <= 9; i++) {
            System.out.println(number + " * " + i + " = " + (number * i));
        }

        sc.close();
    }
}


LEVEL - 03 : 

1. Leap Year Program (using multiple if-else)

import java.util.Scanner;

public class LeapYearIfElse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year;
        System.out.print("Enter a year: ");
        year = sc.nextInt();

        if (year >= 1582) {
            if (year % 400 == 0) {
                System.out.println(year + " is a Leap Year");
            } 
            else if (year % 4 == 0 && year % 100 != 0) {
                System.out.println(year + " is a Leap Year");
            } 
            else {
                System.out.println(year + " is not a Leap Year");
            }
        } 
        else {
            System.out.println("Leap year calculation works only for year >= 1582");
        }

        sc.close();
    }
}



2. Leap Year Program (single condition using logical operators)


import java.util.Scanner;

public class LeapYearSingleCondition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year;
        System.out.print("Enter a year: ");
        year = sc.nextInt();

        if (year >= 1582 && (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {
            System.out.println(year + " is a Leap Year");
        } 
        else if (year >= 1582) {
            System.out.println(year + " is not a Leap Year");
        } 
        else {
            System.out.println("Leap year calculation works only for year >= 1582");
        }

        sc.close();
    }
}