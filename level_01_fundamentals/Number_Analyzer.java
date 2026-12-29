package java_programming_challenges.level_01_fundamentals;

import java.util.Scanner;

public class Number_Analyzer {
        public static final String BLINK = "\u001B[5m";
        public static final String GREEN = "\u001B[32m";
        public static final String RESET = "\u001B[0m";

        public static String center(String text, int width) {
                if (text.length() >= width) {
                        return text;
                }
                int leftPadding = (width - text.length()) / 2;
                int rightPadding = width - text.length() - leftPadding;
                
                return " ".repeat(leftPadding) + text + " ".repeat(rightPadding);
        }

        public static boolean isPrime (long number) {
                if (number <= 1) return false;
                if (number <= 3) return true;
                if (number%2 == 0 || number%3 == 0)
                        return false;
                for (long i = 5; i*i <= number; i+=6) {
                        if ((number%i == 0) || (number%(i+2) == 0))
                                return false;
                }
                return true;
        }

        public static boolean isPalindrome (long number) {
                if (number < 0) return false;
                if (number >= 0 && number < 10) return true;
                
                long rev = 0;
                while (number > rev) {
                        rev = (rev * 10) + (number % 10);
                        number /= 10;
                }
                return number == rev || number == rev/10;   
        }

        public static void main(String[] args) {
                
                System.out.println(BLINK + GREEN + "/*--------- Program for checking a number if pos., neg., even, odd, prime and palindrome------*/" + RESET);
                

                long number;
                Scanner sc = new Scanner(System.in);

                while (true) {
                        System.out.println("Enter a number: (should not exceed 2^64)");
                        String input = sc.nextLine().trim();
                        try {
                                number = Long.parseLong(input);
                                break;
                        } catch (NumberFormatException e) {
                                System.out.println("You've typed either invalid numbers or the range overflown!");
                                
                        }
                }

                String isPos = (number > 0) ? "YES" : "NO";;
                String isNeg   = (number < 0) ? "YES" : "NO";
                String isEven  = (number % 2 == 0) ? "YES" : "NO";
                String isOdd   = (number % 2 != 0) ? "YES" : "NO";
                String isPrimeN = isPrime(number) == true ? "YES" : "NO";
                String isPalindrome = isPalindrome(number) == true ? "YES" : "NO";

                System.out.printf(" %11s %11s %11s %11s %11s %12s %n",  center("Positive", 11), 
                                                                        center("Negative", 11),
                                                                        center("Even", 11), 
                                                                        center("Odd", 11), 
                                                                        center("Prime", 11), 
                                                                        center("Palindrome", 11));
                System.out.println("-------------------------------------------------------------------------");
                System.out.printf("|%9s|%9s|%9s|%9s|%9s|%9s|\n",center(isPos, 11), 
                                                                center(isNeg, 11),
                                                                center(isEven, 11), 
                                                                center(isOdd, 11), 
                                                                center(isPrimeN, 11), 
                                                                center(isPalindrome, 11));
                System.out.println("-------------------------------------------------------------------------");



                // System.out.println(number);
                sc.close();
        }
}
