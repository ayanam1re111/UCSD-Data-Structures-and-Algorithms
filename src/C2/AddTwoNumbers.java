package C2;

import java.util.Scanner;
class AddTwoNumbers{

    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);

        int c=scanner.nextInt();
        int d=scanner.nextInt();
        int r=c+d;
        System.out.println(r);
        scanner.close();

    }
}