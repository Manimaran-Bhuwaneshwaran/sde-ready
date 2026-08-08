/******************************************************************************

Title
Smallest Subarray with Sum Greater Than or Equal to Target

Description
Given an array of positive integers nums and a positive integer target, find the minimal length of a contiguous subarray of which the sum is greater than or equal to target. If no such subarray exists, return 0 instead.

3 different sample I/O

Sample 1

Input: nums = [2, 3, 1, 2, 4, 3], target = 7
Output: 2
Explanation: The subarray [4, 3] has the minimal length of 2 with a sum .
Sample 2

Input: nums = [1, 4, 4], target = 4
Output: 1
Explanation: The subarray [4] has the minimal length of 1.
Sample 3

Input: nums = [1, 1, 1, 1, 1], target = 11
Output: 0
Explanation: No subarray has a sum .
Constraints

*******************************************************************************/
import java.util.*;

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int end = 0, n = nums.length, min = Integer.MAX_VALUE;
        if(n == 0)
            return 0;
        int  sum = nums[0];
        
        for(int start = 0; start < n; start++) {
            while(sum < target) {
                end++;
                if(end > n-1) break;
                sum += nums[end];
            }
            if(sum >= target) {
                min = Math.min(min, end - start + 1);
            }
            sum -= nums[start];
            
        }
        return min == Integer.MAX_VALUE ? 0 : min;
    }
}
public class Main
{
	public static void main(String[] args) {
        Solution sol = new Solution();

        System.out.println("\n=== Testing Problem 2: Smallest Subarray with Sum >= Target ===");
        testProblem2(sol, 7, new int[]{2, 3, 1, 2, 4, 3}, 2);
        testProblem2(sol, 4, new int[]{1, 4, 4}, 1);
        testProblem2(sol, 11, new int[]{1, 1, 1, 1, 1}, 0);
    }

    private static void testProblem2(Solution sol, int target, int[] nums, int expected) {
        int actual = sol.minSubArrayLen(target, nums);
        printResult(nums, target, expected, actual);
    }

    private static void printResult(Object input, Object param, int expected, int actual) {
        boolean passed = (expected == actual);
        String status = passed ? "✅ PASS" : "❌ FAIL";
        
        System.out.printf("%s | Input: %s, Param: %s | Expected: %d | Actual: %d%n", 
            status, Arrays.toString((int[])input), param, expected, actual);
    }
}
