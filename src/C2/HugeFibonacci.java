package C2;

import java.util.*;
//不一定要存数组
//考虑清楚先判断还是先计算，如果其中一种逻辑复杂，及时换另一种，不要死磕
public class HugeFibonacci {
    public static long cir;


    public static Long findCir(long a){

        long b=0;
        long c=1;
        long temp=0;
        long period=0;

        for(int i=2;i<6*a;i++){
;          temp = c;
            c = (c + b) % a;
            b = temp;
            period++;

            if(b==0&&c==1){

                break;
            }


    }   return period;}//直接输出period即可，因为period没有包括开头的0,1
    public static long fibMod(long n,long a){
        if(n<=1) return n;
        long period=findCir(a);
        long s=n%period;
        if(s==0) return 0;//不然如果s=0，不会进入for循环，直接输出余数等于1，错误
        long b=0;
        long c=1;
        for(long i=2;i<=s;i++){
            long temp=c;
            c=(c+b)%a;
            b=temp;

        }
        return c;
    }


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        long a=sc.nextLong();
        long ans=fibMod(n,a);
        System.out.println(ans);
        sc.close();





    }
}
