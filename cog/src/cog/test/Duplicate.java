package cog.test;

public class Duplicate {
	public static void main(String[]args) {
		int [] arr1= {1,2,3,4,5,3,2,4,7};
		
		for(int i=0;i<arr1.length;i++) {
			boolean isDup=false;
			for(int j=i+1;j<arr1.length;j++) {
				if(arr1[i]==arr1[j]) {
					isDup=true;
					break;
				}
			}
			if(isDup) {
				System.out.println(arr1[i]);
			}
		}
		
		
	}
		
}
