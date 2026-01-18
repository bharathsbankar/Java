package dsa.searching;

import java.util.Scanner;
public class BinarySearch {

	public static void main(String[] args) {
		
		int nums[]= {12,23,1,45,6};

		Scanner sc =new Scanner(System.in);
		
		nums=bubbleSort(nums);
		
		System.out.println("list elements : ");
		for (int i : nums) {
			System.out.println(i);
		}
		
		System.out.println("enter the key to search in a list");
		int key = sc.nextInt();


//		int result=binarySearch(nums,key);
		
		int left =0;
		int right = nums.length-1;
		
		int result=recursiveBinarySearch(nums , key, left, right);
		
		
		
		
		if(result !=-1) {
			System.out.println("Element found at index "+result);
			
		}
		else {
			System.out.println("Element not found");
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
	

	public static int binarySearch(int[] nums, int key) {
		//{1,6,12,23,45}
		//key = 6
		int left,right,mid;
		left=0;
		right = nums.length-1;
		while(left<=right) {
			mid = (left+right)/2;
			if(key == nums[mid]) {
				return mid;
				
			}
			
			else if (key < nums[mid]) {
				right = mid -1;
			}
			else {
				left = mid +1;
			}
			
		}
		return -1;
	}

	public static int recursiveBinarySearch(int[] nums, int target, int left, int right) {
		
		
		if(left<=right) {
			int mid = (left + right)/2;
			if (target==nums[mid]) {
				return mid;
				
			}
			
			else if ( target < nums[mid]) {
				return recursiveBinarySearch(nums , target, left, mid-1);
			}
			else {
				return recursiveBinarySearch(nums , target, mid+1, right);

			}
		}
		return -1;
	}
}
