package dataStructureAndAlgorithm.c_recursion;

public class DSA_27_RecursivelyCalculatePower {
/**
DSA: Recursive Power (Binary Exponentiation)
Problem: Calculate n raised to power p (n^p).

Approach: Divide and Conquer using Recursion.
Key Concept:
    n^p = n^(p/2) * n^(p/2)
        -> If p is even
    n^p = n * n^(p/2) * n^(p/2)
        -> If p is odd
Remember:
    1. Calculate halfPower only once to avoid repeated recursion.
    2. If p is even, multiply halfPower by itself.
    3. If p is odd, multiply by n once more.
    4. Base cases: n^0 = 1 and n^1 = n.

Example: n = 2, p = 5 -> 2^5 = 32

Time Complexity: O(log p)
Space Complexity: O(log p) - Recursive Stack
*/

    public int recursivePower(int n, int p) {
        // Base cases
        if (p == 0) return 1;
        if (p == 1) return n;

        // Calculate n^(p/2) only once
        int halfPower = recursivePower(n, p / 2);

        // Even power: halfPower * halfPower
        if (p % 2 == 0) {
            return halfPower * halfPower;
        } else {
            // Odd power: n * halfPower * halfPower
            return n * halfPower * halfPower;
        }
    }
}
