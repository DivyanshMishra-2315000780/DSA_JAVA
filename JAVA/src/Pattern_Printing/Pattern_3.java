package Pattern_Printing;

import java.util.Scanner;

public class Pattern_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rows = 1;
        int star = n;
        while(rows<=n){
            int i =1;
            while(i<=star){
                System.out.print("* ");
                i++;
            }
            rows++;
            star--;
            System.out.println();
        }
    }
}
