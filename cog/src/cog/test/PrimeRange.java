package cog.test;

public class PrimeRange {
	public static void main(String[]args) {
		int start=1;
		int end=10;
		
		for(int i=start;i<=end;i++) {
			int num=i;
			int count=0;
			 for(int j=1;j<=num;j++) {
				 if(num%j==0) {
					 count++;
				 }
			 }
			 if(count==2) {
				 System.out.print(num+" ");
			 }
		}
		}
}
