package dsa.sorting;

public class QuickSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numsList= {3,4,2,1,9,0};
		System.out.println("Elements before sorted");
		for(int i:numsList) {
			System.out.print(i+" | ");
		}
		System.out.println();
		
		int low =0;
		int high = numsList.length-1;
		quicksort(numsList,low,high);
		
		System.out.println("Elements after sorted");
		for(int j:numsList) {
			System.out.print(j+" | ");
		}
		System.out.println();

		

	}

	public static void quicksort(int[] numsListQS, int low, int high) {
		// TODO Auto-generated method stub
		if(low<high) {// if condition to check if at least two elements were present
			int j = partiton(numsListQS,low,high);
			quicksort(numsListQS,low,j-1);
			quicksort(numsListQS,j+1,high);
		}
		
	}

	public static int partiton(int[] numsListP, int low, int high) {
		// TODO Auto-generated method stub
		int pivot = numsListP[low];
		int temp;
		int i = low;
		int j =high;
		
		while(i<j) {
			do {
				i++;
			}while(i<=high && numsListP[i]<=pivot);
//			// if we use dowhile loop for j, then initialize j = low+1
//			do {
			
//				j--;
//				
//			}while(j>=low && numsList[j]>pivot);
			
			while(j>=low && numsListP[j]>pivot) {
				j--;
			}
			
			if(i<j) {
				temp = numsListP[i];
				numsListP[i]=numsListP[j];
				numsListP[j]=temp;
			}
		}

		if(j!=low) {
			temp = numsListP[low];
			numsListP[low]=numsListP[j];
			numsListP[j]=temp;
	}
		
		return j;
	}

}
