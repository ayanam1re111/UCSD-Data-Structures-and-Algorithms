package C3;

import java.util.Scanner;

public class MoneyChange {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int i=sc.nextInt();
        int n=i/10+i%10/5+i%5;
        System.out.println(n);
    }
}
