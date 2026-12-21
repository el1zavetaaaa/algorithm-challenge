package algorithm.challenge.faang_practice.heap;

import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class UglyNumberII264 {
    public static void main(String[] args) {
        System.out.println(nthUglyNumber(5));
    }

    public static int nthUglyNumber(int n) {
        int[] primes = new int[]{2, 3, 5};

        PriorityQueue<Long> uglyHeap = new PriorityQueue<>();
        Set<Long> visited = new HashSet<>();

        uglyHeap.add(1L);
        visited.add(1L);

        long curr = 1L;
        for (int i = 0; i < n; i++) {
            curr = uglyHeap.poll();
            for (int prime : primes) {
                long new_ugly = curr * prime;
                if (!visited.contains(new_ugly)) {
                    uglyHeap.add(new_ugly);
                    visited.add(new_ugly);
                }
            }
        }

        return (int) curr;
    }
}
