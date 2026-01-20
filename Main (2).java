/*import java.awt.*;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        // Number guessing game

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int guess;
        int attempts=0;
        int min;
        int max;
        System.out.println("Welcome to the Number guessing game!");
        System.out.print("Enter the Range (min) : ");
        min = scanner.nextInt();
        System.out.print("Enter the Range (max) : ");
        max = scanner.nextInt();
        int randomNumber = random.nextInt(min,max+1);

        do {
            System.out.print("Enter your guess "+"("+ min + "-"+ max +") :");
            guess = scanner.nextInt();
            attempts++;
            if (guess < randomNumber){
                System.out.println("Dumbshit Too low! try harder bitch!");
            } else if (guess > randomNumber) {
                System.out.println("Dumbshit Too High! try harder bitch!");
            }else {
                if (attempts > 5) {
                    System.out.println("It took you " + attempts + " " + "times to get it right! How f*cking dumb are you b*tch?");
                }else {
                    System.out.println("Damn b*tch you win(SAD)!The number is " + randomNumber + " " + "You've win!! ");
                }
            }
        }while (guess != randomNumber);


        scanner.close();
    }
}
*/

import java.util.Scanner;

public class Main {
    static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        int start;
        System.out.print("How many seconds to countdown from?: ");
        start = scanner.nextInt();

        for (int i = start ; i > 0 ; i--){
            System.out.println(i);
            Thread.sleep(1000);
        }
        System.out.println("HAPPY NEW YEAR!");

        scanner.close();
    }
}