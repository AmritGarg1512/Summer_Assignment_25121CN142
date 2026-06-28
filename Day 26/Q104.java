import java.util.Scanner;

public class Q104 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = 0;

        System.out.println("Q1. What is the capital of India?");
        System.out.println("1. Mumbai   2. Delhi   3. Chennai");
        System.out.print("Your answer: ");
        if (sc.nextInt() == 2) {
            score++;
        }

        System.out.println("Q2. Which language are we learning?");
        System.out.println("1. Java   2. Python   3. C++");
        System.out.print("Your answer: ");
        if (sc.nextInt() == 1) {
            score++;
        }

        System.out.println("Q3. How many bits are there in a byte?");
        System.out.println("1. 4   2. 16   3. 8");
        System.out.print("Your answer: ");
        if (sc.nextInt() == 3) {
            score++;
        }

        System.out.println("Your score is " + score + " out of 3.");
    }
}
