package java_programming_challenges.level_01_fundamentals;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Number_Statistics {
        public static final String GREEN = "\u001B[32m";
        public static final String DEFAULT = "\u001B[0m";

        public static void main(String[] args) {
                System.out.println(GREEN + "The program identifies the characteristics of an array, like finding maximum, minimum, average, sum." + DEFAULT);
                Scanner scanner = new Scanner(System.in);

                System.out.print("Enter the number of elements in the array (N): ");
                int n = scanner.nextInt();

                Map<Integer, Integer> freqMap = new TreeMap<>();
                for (int i = 0; i < n; i++) {
                        int num = scanner.nextInt();
                        freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
                }

                // Track the tallest bar separately for positive (+y) and negative (-y) numbers
                int maxPos = 0;
                int maxNeg = 0;
                for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
                        if (entry.getKey() >= 0) {
                                maxPos = Math.max(maxPos, entry.getValue());
                        } else {
                                maxNeg = Math.max(maxNeg, entry.getValue());
                        }
                }

                System.out.println("\nBi-directional Frequency Histogram:");

                // 1. Upper quadrant (+y): non-negative numbers grow UPWARD
                for (int row = maxPos; row >= 1; row--) {
                        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
                                if (entry.getKey() >= 0 && entry.getValue() >= row) {
                                        System.out.printf("%4s", "*");
                                } else {
                                        System.out.printf("%4s", " ");
                                }
                        }
                        System.out.println();
                }

                // 2. Center X-Axis labels
                for (int key : freqMap.keySet()) {
                        System.out.printf("%4d", key);
                }
                System.out.println();

                // 3. Lower quadrant (-y): negative numbers grow DOWNWARD
                for (int row = 1; row <= maxNeg; row++) {
                        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
                                if (entry.getKey() < 0 && entry.getValue() >= row) {
                                        System.out.printf("%4s", "*");
                                } else {
                                        System.out.printf("%4s", " ");
                                }
                        }
                        System.out.println();
                }

                scanner.close();
        }
}
