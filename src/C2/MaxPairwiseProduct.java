package C2;

import java.util.*;

public class MaxPairwiseProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] num=new long[n];
        long maxFir=Math.max(num[0],num[1]);
        long maxSec=Math.min(num[0],num[1]);
        for (int i = 0; i < num.length; i++) {
            long c=sc.nextInt();
            if (c > maxFir) {
                maxSec = maxFir;
                maxFir = c;
            } else if (c > maxSec) {
                maxSec = c;
            }
        }

        System.out.println( maxFir*maxSec);


    }


}