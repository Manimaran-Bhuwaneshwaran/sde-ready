/******************************************************************************
Title
Maximum Sum of K-Length Subarray

Description
Given an array of integers nums and a positive integer k, find the maximum sum that can be obtained by summing any contiguous subarray of exactly length k.

3 different sample I/O

Sample 1

Input: nums = [1, 4, 2, 10, 2, 3, 1, 0, 20], k = 4
Output: 24
Explanation: The contiguous subarray [3, 1, 0, 20] has the maximum sum of 24.
Sample 2

Input: nums = [2, 3], k = 2
Output: 5
Explanation: The only subarray of length 2 is [2, 3], which sums to 5.
Sample 3

Input: nums = [-1, -2, -3, -4], k = 2
Output: -3
Explanation: The maximum sum is obtained from the subarray [-1, -2].
Constraints


*******************************************************************************/
import java.util.*;

class Solution {
    public int maxSumKLength(int[] nums, int k) {
        int start = 0, end = k, n = nums.length, sum = 0;
        while(start < k) {
            sum += nums[start++];
        }
        int max = sum;
        start = 0;
        while(end < n) {
            sum -= nums[start++];
            sum += nums[end++];
            max = Math.max(max, sum);
        }
        
        return max; 
    }
}
public class Main
{
	public static void main(String[] args) {
        Solution sol = new Solution();

        System.out.println("=== Testing Problem 1: Maximum Sum of K-Length Subarray ===");
        testProblem1(sol, new int[]{1, 4, 2, 10, 2, 3, 1, 0, 20}, 4, 24);
        testProblem1(sol, new int[]{2, 3}, 2, 5);
        testProblem1(sol, new int[]{-1, -2, -3, -4}, 2, -3);
    }

    private static void testProblem1(Solution sol, int[] nums, int k, int expected) {
        int actual = sol.maxSumKLength(nums, k);
        printResult(nums, k, expected, actual);
    }

    private static void printResult(Object input, Object param, int expected, int actual) {
        boolean passed = (expected == actual);
        String status = passed ? "✅ PASS" : "❌ FAIL";
        
        System.out.printf("%s | Input: %s, Param: %s | Expected: %d | Actual: %d%n", 
            status, Arrays.toString((int[])input), param, expected, actual);
    }
}
