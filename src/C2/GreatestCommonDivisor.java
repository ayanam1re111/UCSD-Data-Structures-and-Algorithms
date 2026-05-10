package C2;

import java.util.Scanner;

public class GreatestCommonDivisor {
    public static int Gcd(int a,int b){
        //欧几里得辗转相除法
        while(a!=0){
            int temp=a;
            a=b%a;
            b=temp;


        }
        return b;




    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int ans=Gcd(a,b);
        System.out.println(ans);
    }
}
