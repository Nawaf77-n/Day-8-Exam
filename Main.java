import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        /*
        1- Write a Java program that accept three numbers from the user and print the largest number .
         */

        Scanner input = new Scanner(System.in);

        System.out.println("Enter three numbers: ");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();

        if (num1 > num2 && num1 > num3) {
            System.out.println("Largest Number is: " + num1);
        } else if (num2 > num1 && num2 > num3) {
            System.out.println("Largest Number is: " + num2);
        } else if (num3 > num1 && num3 > num2) {
            System.out.println("Largest Number is: " + num3);
        } else {
            System.out.println("Wrong input");
        }


        /*
        2- Write a Java program that accept a String and a number from the user, then print the character at the given index( the number) .
         */

        System.out.println("Enter a string: ");
        input.nextLine();
        String string_input = input.nextLine();

        System.out.println("Enter a number which refers to the letter index you want: ");
        int character = input.nextInt();

        System.out.println("The letter is: " + string_input.charAt(character - 1));


        /*
       3- Write a Java program that allows the user to enter numbers repeatedly until they choose to stop, then displays the total sum of all entered numbers.
         */

        int sum = 1;

        int i = -1;
        while (i <= 0) {
            System.out.println("Enter a number: \nenter -1 to exit");
            int num_sum = input.nextInt();
            sum += num_sum;

            if (num_sum == -1) {
                i = 1;
            }
        }

        System.out.println( "The sum is: "  + sum);


        /*
       4- Write a Java program to determine whether each number in a given array is positive or negative.
  -  Original Array:
      [10, -21 , 30, 31, -25]
     -  Expected Output:
     10  is a positive number
     -21 is a negative number
      30 is a positive number
      31 is a positive number
     -25 is a negative number
         */

        int[] arr = {10, -21, 30, 31, -25};

        for (int l : arr) {
            if (l > 0) {
                System.out.println(l + " is a positive number");
            } else if (l < 0) {
                System.out.println(l + " is a negative number");
            } else {
                System.out.println(l + " is zero");
            }
        }
        


        /*
        5- Write a Java program to find the shortest word in a given array of strings
- Original Array:
    [“Tuwaiq”, “Bootcamp” , “Student”,”JAVA”]
    - Expected Output:
     JAVA
         */

        String[] names_arr = {"Tuwaiq", "Bootcamp", "Student", "JAVA"};

//        String shortest = names_arr[0];
//
//        for (int n = 0; n <= names_arr.length - 1; n++) {
//
//
//            int i = 1;
//            i++;
//
//            if (names_arr[n].length() < names_arr[i].length())              //Doesn't work
//                shortest = names_arr[n];
//        }
//
//        System.out.println(shortest);

        if (names_arr[0].length() < names_arr[1].length() && names_arr[0].length() < names_arr[2].length() && names_arr[0].length() < names_arr[3].length()) {
            System.out.println(names_arr[0]);
        } else if (names_arr[1].length() < names_arr[0].length() && names_arr[1].length() < names_arr[2].length() && names_arr[1].length() < names_arr[3].length()) {
            System.out.println(names_arr[1]);
        } else if (names_arr[2].length() < names_arr[0].length() && names_arr[2].length() < names_arr[1].length() && names_arr[2].length() < names_arr[3].length()) {
            System.out.println(names_arr[2]);
        } else if (names_arr[3].length() < names_arr[0].length() && names_arr[3].length() < names_arr[1].length() && names_arr[3].length() < names_arr[2].length()) {
            System.out.println(names_arr[3]);
        }
    }
}