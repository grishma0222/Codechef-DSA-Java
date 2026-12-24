import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int a=sc.nextInt();
            int d=sc.nextInt();
            int l=sc.nextInt();
            int r=sc.nextInt();
            int k=sc.nextInt();
            int time=a;
            for(int i=1;i<=k;i++){
                if(time>=l && time<=r){
                    time=r+1;
                }
                if(i<k){
                    time +=d;
                }
            }
            System.out.println(time);
        }
        sc.close();
    }
}
