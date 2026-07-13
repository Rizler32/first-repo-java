package org.example;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public final class PrimeGaps {

    private PrimeGaps() {} // not instantiable class

    /**
     * print all prime gaps up to last prime less than or equal to n
     * @param n the upper limit for finding primes
     */
    public static void printPrimeGaps(final int n) {
        // print all prime gaps up to last prime less than or equal to n
        int last_prime = 2;
        for (int i = 3; i <= n; ++i) {
            if (isPrime(i)) {
                System.out.println("  " + (i - last_prime));
                last_prime = i;
            }
        }
    }

    /**
     * print simple stats of all prime gaps up to last prime less than or equal to n.
     * Prints <code>number of gaps</code>, <code>average gap</code>, and <code>a map of each gap's first appearance</code>
     * 
     * @param n the upper limit for finding primes
     */
    public static void printStats(final int n) {
        List<Integer> gaps = allGapsUntil(n);
        
        int numberOfGaps = gaps.size();
        int sumOfGaps = 0;
        for (int gap : gaps) {
            sumOfGaps += gap;
        }

        double averageGap = (double) sumOfGaps / numberOfGaps;
        System.out.println("Number of gaps: " + numberOfGaps);
        System.out.println("Average gap: " + averageGap);

        // map of each gap's first appearance
        System.out.println("Gap first appearances:");
        // 1\t|\t0 
        // 2\t|\t1
        // 4\t|\t3
        // 6\t|\t8
        // 8\t|\t23
        // 10\t|\t33
        // 12\t|\t45
        // ...
        
        // find first appearances of each gap
        // obtain a map of each gap's first appearance
        // key: gap, value: first appearance
        Map<Integer, Integer> gapFirstAppearances = new TreeMap<>();
        int index = 0;
        for (int gap : gaps) {
            if (!gapFirstAppearances.containsKey(gap)) {
                gapFirstAppearances.put(gap, index);
            }
            index++;
        }

        for (Map.Entry<Integer, Integer> entry : gapFirstAppearances.entrySet()) {
            System.out.println("  " + entry.getKey() + "\t|\t" + entry.getValue());
        }
    }

    public static boolean isPrime(final int n) {
        if (n < 2) return false;
        for (int i = 2; i*i <= n; ++i) {
            if (n % i == 0) return false;
        }
        return true;
    }

    /**
     * obtain a list of all prime numbers up to last prime less than or equal to n
     * @param n the upper limit for finding primes
     */
    public static List<Integer> allPrimesUntil(final int n) {
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= n; ++i) {
            if (isPrime(i)) {
                primes.add(i);
            }
        }
        return primes;
    }

    /**
     * obtain a list of all prime gaps up to last prime less than or equal to n
     * @param n the upper limit for finding primes
     * @return a list of all prime gaps
     */
    public static List<Integer> allGapsUntil(final int n) {
        List<Integer> gaps = new ArrayList<>();
        int lastPrime = 2;
        for (int i = 3; i <= n; ++i) {
            if (isPrime(i)) {
                gaps.add(i - lastPrime);
                lastPrime = i;
            }
        }
        return gaps;
    }
}
