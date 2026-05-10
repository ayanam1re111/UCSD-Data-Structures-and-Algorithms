package C2;

import java.util.Scanner;

public class LeastCommonMultiple {
    public static long Gcd(long a,long b){
        //欧几里得辗转相除法
        while(a!=0){
            long temp=a;
            a=b%a;
            b=temp;


        }
        return b;};

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long a=sc.nextLong();
        long b=sc.nextLong();
        long cd=Math.abs(a)/Gcd(a,b)*Math.abs(b);
        System.out.println(cd);

    }
}
