/******************************************************************************

Merge sort

split array by left half and right half untill length reaches 1
join the left and right -> core sorting logic, copyting from left / right
if it is lesser value, then fill left, then fill right


*******************************************************************************/
import java.util.*;

public class Main
{
	public static void main(String[] args) {
	    int[] arr = {10, 4, 3, 45, 100, 43, 23, 83};
	    System.out.println(Arrays.toString(arr));
		mergeSort(arr);
	    System.out.println(Arrays.toString(arr));
	}
	
	public static void mergeSort(int[] arr) {
	    int n = arr.length;
	    if(n<2) {
	        return;
	    }
	    int mid = n/2;
	    int[] left = new int[mid];
	    int[] right = new int[n - mid];
	    for(int i = 0; i< mid; i++) {
	        left[i] = arr[i];
	    }
	    for(int i = mid; i< n; i++) {
	        right[i - mid] = arr[i];
	    }
	    mergeSort(left);
	    mergeSort(right);
	    
	    merge(arr, left, right);
	}
	
	public static void merge(int[] arr, int[] left, int[] right) {
	    int i = 0, j = 0, k = 0;
	    
	    while(i < left.length && j < right.length) {
	        if(left[i] <= right[j]) {
	            arr[k++] = left[i++];
	        }else {
	            arr[k++] = right[j++];
	        }
	    }
	    
	    while(i < left.length) {
	        arr[k++] = left[i++];
	    }
	    while(j < right.length) {
	        arr[k++] = right[j++];
	    }
	}
}