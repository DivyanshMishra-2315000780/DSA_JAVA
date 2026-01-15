package Pattern_Printing;

import java.util.Scanner;

public class Patteren_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int row = 1;
        int space =0;
        int star = n;
        while(row<=n){
            int i =0;
            while(i<=space){
                System.out.print("  ");
//                space += 2;
                i++;
            }
            int j =1;
            while (j<=star){
                System.out.print("* ");
                j++;
            }
            row++;
            star--;
            space+=2;
            System.out.println();
        }
    }
}
