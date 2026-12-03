
// Temperature converter: convert 36.6 °C to Fahrenheit using F = C * 9 / 5 + 32. Use final for the constants where it makes sense.
import java.util.Arrays;
import java.util.Scanner;

public class p1 {

    public static void main(String[] args) {
        // temperature();
        // secondConvo();
        // digitTool();
        // circleRadius();
        // leapYear();
        // bigInt();
        // triangleValidity();
        // evenOrOdd();
        // numberType();
        // largestNumber();
        // leapYearWithInput();
        // passwordChecker();
        // ElectricityBill();
        // triangleType();
        // dayOfWeek();
        // VowelOrConsonant();
        // printNumbers();
        // countDown();
        // sumOfN();
        // sumEvenOdds();
        // table();
        // factorial();
        // digitCount();
        // reverseNumber();
        // pettern1();
        // System.out.println(max(5, 1));
        // System.out.println(max3(5, 1,8));
        // printNumbersDown(8);
        // printNumbersUp(8,1);
        // sumNumbers(100, 0);
        array();
    }

    static void temperature() {
        double temperature = 36.6;

        System.out.println("Fahrenheit:" + ((double) (temperature * 9 / 5 + 32)));
    }

    static void secondConvo() {
        final int TOTAL_SECOND = 10000;
        int hours = TOTAL_SECOND / 3600;
        int seconds = TOTAL_SECOND % 60;
        int minutes = (TOTAL_SECOND % 3600) / 60;

        System.out.println(hours + ":" + minutes + ":" + seconds);

    }

    static void digitTool() {
        final int number = 7391;

        int lastDigit = number % 10;
        int firstDigit = number / 1000;

        // total
        int secondDigit = (number / 100) % 10;
        int thirdDigit = (number % 100) / 10;
        int total = firstDigit + secondDigit + thirdDigit + lastDigit;
        System.out.println("Last digit: " + lastDigit);
        System.out.println("First digit: " + firstDigit);
        System.out.println("total:  " + total);
    }

    static void circleRadius() {
        final double radius = 7.5;
        final double pi = 3.14;
        double area = pi * radius * radius;
        double circumference = 2 * pi * radius;

        System.out.println("area: " + area + "\ncircumference: " + circumference);
    }

    static void leapYear() {
        final int year = 2026;
        boolean condition1 = year % 4 == 0;
        boolean condition2 = year % 100 != 0;

        boolean condition3 = year % 400 == 0;
        System.out.println(condition1 + "" + condition2 + "" + condition3);
        System.out.println(((condition1 && condition2) || condition3));
    }

    static void bigInt() {
        int a = 14, b = 29, c = 21;

        int bigNumber = (a > b) ? (a > c) ? a : c : (b > c) ? b : c;
        System.out.println(bigNumber);

    }

    static void triangleValidity() {
        int a = 2, b = 3, c = 5;

        boolean validity = a + b > c && a + c > b && b + c > a;
        System.out.println(validity);
    }

    static void evenOrOdd() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int number = sc.nextInt();

        // System.out.println(number);

        if (number % 2 == 0) {
            System.out.println("The number " + number + " is even");
        } else {
            System.out.println("The number " + number + " is odd");
        }
    }

    static void numberType() {
        // positive, negative or zero

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        if (number == 0) {
            System.out.println("The entered number is Zero");
        } else if (number > 0) {
            System.out.println("The number id positive");

        } else {
            System.out.println("The number is negative");
        }
    }

    static void largestNumber() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the numbers: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();

        if (num1 > num2) {
            if (num1 > num3) {
                System.out.println("The largest number is: " + num1);
            } else {
                System.out.println("The largest number is: " + num3);
            }
        } else {
            if (num2 > num3) {
                System.out.println("The largest number is: " + num2);
            } else {
                System.out.println("The largest number is: " + num3);
            }
        }
    }

    static void leapYearWithInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the year: ");
        int year = sc.nextInt();

        if ((year % 4 == 0) && (year % 100 != 0)) {
            System.out.println("The year " + year + " is a leap year ");
        } else {
            System.out.println("The year " + year + " is not a leap year ");
        }
    }

    static void passwordChecker() {
        String pass = "java123";
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Password: ");
        String userpassword = sc.nextLine();

        if (userpassword.equals(pass)) {
            System.out.println("Login successful");
        } else {
            System.out.println("Opps!, Login unsuccessful");
        }

    }

    static void ElectricityBill() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter brunt unit: ");
        int unit = sc.nextInt();

        int totalBill = 0;

        if (unit <= 100) {
            totalBill = unit * 5;
        } else if (unit <= 200) {
            totalBill = (100 * 5) + ((unit - 100) * 7);
        }

        if (unit > 200) {
            totalBill = (100 * 5) + (100 * 7) + ((unit - 200) * 10);
        }

        System.out.println("Your bill is " + totalBill);
    }

    static void triangleType() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three sides: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (!(a + b > c && a + c > b && b + c > a)) {
            System.out.println("Not a valid triangle");
        } else if (a == b && b == c) {
            System.out.println("Equilateral");
        } else if (a == b || b == c || a == c) {
            System.out.println("Isosceles");
        } else {
            System.out.println("Scalene");
        }
    }

    static void dayOfWeek() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the day: ");
        int dayNumber = sc.nextInt();

        // normal switch case
        switch (dayNumber) {
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
            default:
                System.out.println("No match found!");
                break;
        }

        switch (dayNumber) {
            case 1 -> System.out.println("Sunday");
            case 2 -> System.out.println("Monday");
            case 3 -> System.out.println("Tuesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
            default -> System.out.println("No match found!");
        }
    }

    static void VowelOrConsonant() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the character: ");

        char chatracter = sc.next().toLowerCase().charAt(0);

        if (!Character.isLetter(chatracter)) {
            System.out.println("not a valid character!");
        } else {
            switch (chatracter) {
                case 'a', 'e', 'i', 'o', 'u' ->
                    System.out.println("The Entered Character " + chatracter + " is a vowel");
                default -> System.out.println("The Entered Character " + chatracter + " is a consonant");
            }
        }

    }

    static void printNumbers() {

        for (int n = 1; n <= 20; n++) {
            System.out.print(n + " ");
        }
        System.out.println(" ");

        int n = 1;
        while (n <= 20) {
            System.out.print(n + " ");
            n++;
        }

    }

    static void countDown() {

        for (int number = 10; number > 0; number--) {
            System.out.println(number);
        }
        System.out.println("Liftoff!");
    }

    static void sumOfN() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number: ");
        int number = sc.nextInt();
        System.out.println(number);
        int total = 0;

        for (int i = 1; i <= number; i++) {
            total += i;
        }
        System.out.println(total);
    }

    static void sumEvenOdds() {
        int sumOfEven = 0;
        int sumOfOdd = 0;

        for (int i = 1; i <= 50; i++) {
            if (i % 2 == 0) {
                sumOfEven += i;
            } else {
                sumOfOdd += i;
            }
        }

        System.out.println(sumOfEven + " " + sumOfOdd);
    }

    static void table() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " * " + i + " = " + number * i);
        }
    }

    static void factorial() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = sc.nextInt();
        int factorial = 1;
        if (number == 0) {
            System.out.println("factorial of 0 is 1");
        } else {
            for (int i = 1; i <= number; i++) {
                factorial = factorial * i;
            }
            System.out.println("factorial of " + number + " is " + factorial);
        }
    }

    static void digitCount() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        int count = 0;
        // int updatedNumber = 0;
        while (number > 0) {
            count++;
            number = number / 10;
        }

        System.out.println("count: " + count);
    }

    static void reverseNumber() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = sc.nextInt();
        int n = number;
        int new_number = 0;

        while (n > 0) {
            new_number = new_number * 10 + (n % 10);

            n = n / 10;

        }
        System.out.println("new Number: " + new_number);
        // Palindrome
        if (number == new_number) {
            System.out.println("The number " + number + " palindrome");
        } else {
            System.out.println("not a palindrome");
        }
    }

    static void pettern1() {
        int n = 5;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }

    static void greet(String name) {
        System.out.println("name: " + name);
    }

    static int square(int n) {

        return n * n;
    }

    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    static int max(int n1, int n2) {

        return n1 > n2 ? n1 : n2;
    }

    static int max3(int n1, int n2, int n3) {

        return max(max(n1, n2), n3);
    }

    static void printNumbersDown(int n) {
        if (n >= 1) {
            System.out.println("number: " + n);
            printNumbersDown(n - 1);
        } else {
            System.out.println("Word Done!");
        }

    }

    static void printNumbersUp(int n, int i) {

        // int i = 1;
        if (i <= n) {
            System.out.println("number: " + i);
            i++;
            printNumbersUp(n, i);

        } else {
            System.out.println("Word Done!");
        }
    }

    static int sumNumbers(int n, int total) {
        if (n >= 1) {
            sumNumbers(n - 1, total + n);
            return total + n;
        } else {
            System.out.println("total: " + total);
            return total + n;
        }
    }

    static void array() {

        // ==============================================================
        int[] arr = new int[] { -20, 2, 3, 4, 5 , 9};
        int[] arr1 = { 1, 2, 3, 6, 8 };
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        System.out.println("Enhanced for loop: ");
        for (int x : arr) {
            System.out.println(x);
        }

        // ================================================================
        int total = 0;
        for (int x : arr) {
            total += x;
        }
        double avg = (double) total / arr.length;
        System.out.println("avg: " + avg + " total: " + total);

        // ================================================================
        int largest = arr[0];
        int smallest = arr[0];
        for (int x : arr) {
            if (x > largest) {
                largest = x;
            } else if (x < smallest) {
                smallest = x;
            } else {
                System.out.println("Ignore the element!!!");
            }
        }
        System.out.println("smallest: " + smallest + " largest: " + largest);

        // ================================================================

        int evenNumber = 0;
        for (int x : arr1) {
            if (x % 2 == 0) {
                evenNumber += 1;
            }

        }
        System.out.println("evenNumber: " + evenNumber);

        // ====================================================
        int target = 9;
        for (int i = 0; i < arr.length; i++) {
           if(arr[i] == target){
            System.out.println(i);
            break;
           }
           else{
            System.out.println("Not Found!");
           }
        }
  
        // ====================================================

        int[] revered_array =  new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
           revered_array[(arr.length - 1) - i] = arr[i];

        }
        System.out.println(Arrays.toString(revered_array));
    }


}



