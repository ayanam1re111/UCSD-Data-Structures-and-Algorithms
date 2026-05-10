package C2;

import java.util.Scanner;

public class FibonacciNumber {
    public static void main(String[] args){

        long b=0;
        long tem=0;
        long c=0;
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(long i=0;i<=n;i++){
            if(i==0){
                c=0;
            }else if(i==1){
                c=1;
            }else{
                tem=c;
                c=c+b;
                b=tem;
            }

        }
        System.out.println(c);
    }
}
