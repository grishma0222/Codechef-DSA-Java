# Quiet-Hour Alarm

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green) ![Contest](https://img.shields.io/badge/Contest-Codeforces%20Round%201143%20(Div.%203)-orange)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** 328 ms  
**Memory:** 964 KB  
**Submitted:** 2026-12-24T15:35:23.646Z  

```java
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

```

---

[View on Codeforces](https://codeforces.com/contest/2305/my)