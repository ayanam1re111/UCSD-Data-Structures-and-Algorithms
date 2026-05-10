package C2;

import java.util.Scanner;

public class LastDigitOfFib {
    public static void main(String[] args){

        long b=0;
        long tem=0;
        long c=0;
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        n=n%60;//pisano周期：模10的周期为60
        for(long i=0;i<=n;i++){
            if(i==0){
                c=0;
            }else if(i==1){
                c=1;
            }else{
                tem=c;
                c=(c+b)%10;
                b=tem;
            }//若不在迭代过程中取末尾数，在比如n=139时，会溢出long

        }
        System.out.println(c);
    }
}
