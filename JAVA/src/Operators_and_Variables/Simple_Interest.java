package Operators_and_Variables;

import java.util.Scanner;

public class Simple_Interest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the principal :");
        int p = sc.nextInt();
        System.out.print("Enter the rate :");
        int r = sc.nextInt();
        System.out.print("Enter the time :");
        int t = sc.nextInt();
        int si = (p * r * t) / 100 ;
        System.out.println("Simple Interest is : " + si);
    }
}
