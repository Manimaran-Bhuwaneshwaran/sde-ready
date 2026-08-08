/******************************************************************************

Title: Sum of Two Squares (Sorted Array)

Description:
You are given a sorted array of positive integers nums. Your task is to determine if there exist two distinct indices  and  such that the sum of the squares of the elements at these indices equals a given target integer target.

Because the array is already sorted, you should implement an efficient solution using the two-pointer approach to achieve linear time complexity.

Sample I/O:

Sample 1:
Input: nums = [2, 3, 5, 8, 11], target = 34
Output: True (Explanation: )
Sample 2:
Input: nums = [1, 4, 6, 10], target = 20
Output: False (Explanation: No two squares sum to 20)
Sample 3:
Input: nums = [1, 2, 3, 4, 5], target = 25
Output: True (Explanation: )
Constraints:

The input array nums is strictly increasing.
Time Complexity Goal: 
Space Complexity Goal: 

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		int[] nums = new int[]{2, 3, 5, 8, 11};
		int target = 34;
		System.out.println(squareTwoSum(nums, target));
		
		nums = new int[]{1, 4, 6, 10};
		target = 20;
		System.out.println(squareTwoSum(nums, target));
		
		nums = new int[]{1, 2, 3, 4, 5};
		target = 25;
		System.out.println(squareTwoSum(nums, target));
	}
	public static String squareTwoSum(int[] nums, int target) {
	    
		int left = 0, right = nums.length -1;
		
		while(left < right) {
		    int sum = sumOfSquares(nums[left], nums[right]);
		  //  System.out.println(sum);
		    if(sum == target) {
		        return "True";
		    } else if (sum < target) {
		        left++;
		    } else {
		        right--;
		    }
		}
        return "False";
	}
	public static int sumOfSquares(int num1, int num2) {
	   // System.out.format("%d %d \n", num1, num2);
	    return (num1 * num1) + (num2 * num2);
	}
}
