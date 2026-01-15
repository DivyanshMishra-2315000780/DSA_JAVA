package Pattern_Printing;

import java.util.Scanner;

public class Pattern_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int row =1;
        int space = n-1;
        int star = 1;
        while(row<=n){
            int i = 1;
            while (space >= i){
                System.out.print("  ");
                i++;
            }
            int j = 1 ;
            while (star >= j){
                System.out.print("* ");
                j++;
            }
            row++;
            star += 2;
            space --;
            System.out.println();
        }
    }
}
