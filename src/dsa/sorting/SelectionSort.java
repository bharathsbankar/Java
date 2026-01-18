package dsa.sorting;

public class SelectionSort {

public static void main(String[] args) {
		
		int nums[]= {12,23,1,45,6};

	
		System.out.println("list elements before sorting : ");
		for (int i : nums) {
			System.out.print(i+" ");
		}
		System.out.println();
		nums=selectionSort(nums);
		
		System.out.println("list elements after sorting : ");
		for (int i : nums) {
			System.out.print(i+" ");
		}
		


		
		
	}

	public static int[] selectionSort(int[] nums) {
		// TODO Auto-generated method stub
		int length = nums.length;
		int temp;
		int min;//stores minimaum index
		//{12,23,1,45,6}
		for (int i=0;i<length-1;i++) {
			min=i;
			for(int j = i+1; j < length; j++) {
				if (nums[j]< nums[min]) {
					min=j;
				}	
			}
			if ( min != i) {
				temp = nums[i];
				nums[i]=nums[min];
				nums[min]=temp;
			}
		}
		return nums;
	}

}
