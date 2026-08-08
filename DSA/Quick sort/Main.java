/******************************************************************************

Quick sort

untill low < high
    partition array and find pivot
    perfrom quick sort for [low: pivot] && [pivot: high]
    
partitioning array includes
    choosing last element as pivot
    moving elements less than pivot to left
    moving elemnets greater than pivot to right
    return pivot


*******************************************************************************/
import java.util.*;

public class Main
{
	public static void main(String[] args) {
	    int[] arr = {10, 4, 3, 45, 100, 43, 23, 83};
	    System.out.println(Arrays.toString(arr));
		quickSort(arr, 0, arr.length-1);
	    System.out.println(Arrays.toString(arr));
	}
	public static void quickSort(int[] arr, int low, int high) {
	    if(low <high) {
	        int pivot = partition(arr, low, high);
	        quickSort(arr, low, pivot - 1);
	        quickSort(arr, pivot + 1, high);
	    }
	}
	public static int partition(int[] arr, int low, int high) {
	    int pivot = arr[high];
	    int i = low - 1;
	    for(int j = low; j < high; j++) {
	        if(arr[j] < pivot) {
	            i++;
	            swap(arr, i, j);
	        }
	    }
	    swap(arr, i + 1, high);
	    return i + 1;
	}
	private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}