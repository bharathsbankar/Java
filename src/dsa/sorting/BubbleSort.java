package dsa.sorting;


public class BubbleSort {

	public static void main(String[] args) {
		
		int nums[]= {12,23,1,45,6};

	
		System.out.println("list elements before sorting : ");
		for (int i : nums) {
			System.out.print(i+" ");
		}
		System.out.println();
		nums=bubbleSort(nums);
		
		System.out.println("list elements after sorting : ");
		for (int i : nums) {
			System.out.print(i+" ");
		}
		


		
		
	}

	public static int[] bubbleSort(int[] nums) {
		// TODO Auto-generated method stub
		int length = nums.length;
		int temp;
		for(int i= 0;i<length-1;i++) {
			for (int j =0;j<length -1 -i;j++) {
				if(nums[j]>nums[j+1]) {
					temp=nums[j];
					nums[j]=nums[j+1];
					nums[j+1] = temp;
				}
			}
		}
		return nums;
	}




}
