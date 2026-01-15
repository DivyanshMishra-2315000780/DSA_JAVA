package Pattern_Printing;

import java.util.Scanner;

public class Pattern_26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int row =1;
        int space = n-1;
        int star = 1;
        while(row<=n){
            int i = 1;
            while (space >= i){
                System.out.print("\t");
                i++;
            }
            int j = 1 ;
            int val =1;
            while (star >= j){
                System.out.print(val + "\t");
                val++;
                j++;
            }
            row++;
            star += 2;
            space --;
            System.out.println();
        }
    }
}
