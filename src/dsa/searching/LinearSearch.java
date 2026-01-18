package dsa.searching;

import java.util.Scanner;
public class LinearSearch {

	public static void main(String[] args) {
		
		int nums[]= {12,23,1,45,6};

		Scanner sc =new Scanner(System.in);
		

		
		System.out.println("list elements : ");
		for (int i :nums) {
			System.out.println(i);
		}
		
		System.out.println("enter the key to search in a list");
		int key = sc.nextInt();

		int result=linearSearch(nums,key);
		
		if(result !=-1) {
			System.out.println("Element found at index "+result);
			
		}
		else {
			System.out.println("Element not found");
		}
		
		
		
		
	}




	public static int linearSearch(int[] numsList, int target) {
		// TODO Auto-generated method stub
		for(int i=0;i<numsList.length;i++) {
			if(numsList[i]==target) {
				return i;
			}
		}
		
		return -1;
	}

}
