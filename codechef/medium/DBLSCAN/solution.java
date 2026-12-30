import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
		    int n=sc.nextInt();
		    int x=sc.nextInt();
		    int[] a=new int[n];
		    int sum=0;
		    for(int i=0;i<n;i++){
		        a[i]=sc.nextInt();
		        sum +=a[i];
		    }
		    int[] freq=new int[101];
		    for(int i=0;i<n;i++){
		        freq[a[i]]++;
		    }
		    int tot=Math.abs(sum-x);
		    for(int i=0;i<=100;i++){
		        if(freq[tot]==1){
		            System.out.println("YES");
		            break;
		        }
		        else{
		            System.out.println("NO");
		            break;
		        }
		    }
		    
		}

	}
}
