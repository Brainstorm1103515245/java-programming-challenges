package java_programming_challenges.level_01_fundamentals;
import java.math.BigInteger;
import java.util.Scanner;

public class Multiplication_Table {
        public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);
                
                System.out.println("Enter a number for generating Multiplication Table: ");
                BigInteger number = scanner.nextBigInteger();

                for (int i = 1; i <= 10; i++) {
                        BigInteger multiplier = BigInteger.valueOf(i);
                        BigInteger result = number.multiply(multiplier);
                        System.out.println(number + " x " + multiplier + " = " + result);
                }
                scanner.close();
        }
}
