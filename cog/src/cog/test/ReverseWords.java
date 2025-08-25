package cog.test;

public class ReverseWords {
	public static void main(String[]args) {
		String str="Hello AG WelCome";
		String res="";
		
		String [] words=str.split(" ");
		
		for(int i=words.length-1;i>=0;i--) {
			res=res+words[i];
			
			if(i>0) {
				res=res+" ";
			}	
		}
		System.out.println(res);
	}
}
