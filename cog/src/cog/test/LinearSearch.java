package cog.test;

public class LinearSearch {
	 public static void main(String[] args) {
	        int[] arr1 = {1, 2, 3, 4, 5, 3, 2, 4, 7};
	        int target=4;
	        
	        for (int i = 0; i < arr1.length; i++) {
	        	if(arr1[i]==target) {
	        		System.out.println("element "+target+" is found at "+i);
	        		break;
	        	}
	        }
	 }
	 
}
