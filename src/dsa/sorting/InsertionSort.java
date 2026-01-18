package dsa.sorting;

public class InsertionSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int nums[]= {12,23,1,45,6};
		int size=nums.length;
		int key,j;
		
		System.out.println("list elements before sorting : ");
		for (int i : nums) {
			System.out.print(i+" ");
		}
		System.out.println();
		
		for ( int i=1;i<size;i++) {
			
			key = nums[i];
			j=i-1;
			
			while(j>=0 && key < nums[j] ) {
				nums[j+1]=nums[j];
				j--;
				
			}
			if(j!=(i-1)) {
				nums[j+1]=key;
			}
			
		}
		

		System.out.println("list elements after sorting : ");
		for (int i : nums) {
			System.out.print(i+" ");
		}
		
	}

}
