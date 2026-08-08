/******************************************************************************

33. Search in Rotated Sorted Array
https://leetcode.com/problems/search-in-rotated-sorted-array/description/

approuch
find the portions 
by taking 0'th element as edge and checking from end of array 
for element which is greater than edge
then perfrom binary search on the portion of the array
how to decide to check the portion?
if the taget is less than edge then check the second portion
else check the first portion

*******************************************************************************/
import java.util.*;

public class Main
{
	public static void main(String[] args) {
	    int[] arr = {4,5,6,7,0,1,2};
	    System.out.println("BInary search on rotated-sorted-array");
	    System.out.println(Arrays.toString(arr));
	    System.out.println("Finding element 0");
	    System.out.println(search(arr, 0));
	    System.out.println("Finding element 3");
	    System.out.println(search(arr, 3));
	}
	
	public static int search(int[] nums, int target) {
        int edge = nums[0];
        int n = nums.length;
        int last = n - 1;
        while(last > 0) {
            if(nums[last] > edge) break;
            last--;
        }
        if(target >= edge) {
            return binarySearch(nums, target, 0, last);
        } else {
            return binarySearch(nums, target, last + 1, n - 1);
        }
    }
    public static int binarySearch(int[] nums, int target, int low, int high) {
        while(low <= high) {
            int mid = (low + high) / 2;
            if(target == nums[mid]) 
                return mid;
            else if (target < nums[mid])
                high = mid -1;
            else 
                low = mid + 1;
        }
        return -1;
    }
}