import java.util.*;
public class Main
{
	public static void main(String[] args) {
		int arr[]={1,2,4,5,6,7};
		int sum=0;
		int n=arr.length+1;
		int total=(n*(n+1))/2;
		for (int i=0;i<arr.length;i++){
		    sum=sum+arr[i];
		    }
		System.out.print(total-sum);    
	    
	}}
