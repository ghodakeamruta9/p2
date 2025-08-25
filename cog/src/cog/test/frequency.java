package cog.test;

public class frequency {
    public static void main(String[] args) {
       int []arr= {1,9,7,2,3,4,2,3,2,5,6,5,7,1};
       boolean [] visited=new boolean [arr.length];
       
       for(int i=0;i<arr.length;i++) {
    	   if(visited[i]) {
    		   continue;
    	   }
    	   int count=1;
    	   for(int j=i+1;j<arr.length;j++) {
    		   if(arr[i]==arr[j]) {
    			   visited[j]=true;
    			   count ++;
    		   }
    	   }
    	   System.out.println(arr[i]+" : "+count);
       }
    }
}

