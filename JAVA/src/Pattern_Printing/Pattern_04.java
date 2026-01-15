package Pattern_Printing;

import java.util.Scanner;

public class Pattern_04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int row =1;
        int space = n-1;
        int star =1;
        while(row<=n){
            int i =1;
            //space
            while (i<=space){
                System.out.print("  ");
                i++;
            }
            //star
            int j =1;
            while(j<=star){
                System.out.print("* ");
                j++;
            }
            // next line prep
            row++;
            star++;
            space--;
            System.out.println();
        }
    }
}
