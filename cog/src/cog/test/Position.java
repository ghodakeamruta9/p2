package cog.test;

public class Position {
	public static void main(String[]args) {
		String str="Hello AG WelCome";
		String subStr="AG";
		
		int position=str.indexOf(subStr);
		
		if(position!=-1) {
			System.out.println("Not found");
		}else {
			System.out.println(position);	
		}
	}
}
