package Pattern_Printing;

import java.util.Scanner;

public class Pattern_21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int row =1;
        int space = n+2;
        int star = 1;
        while(row<=n){
            int i =1;
            while(i<=star){
                System.out.print("* ");
                i++;
            }
            int j=1;
            while(j<=space){
                System.out.print("  ");
                j++;
            }
            int k =1;
            if(row == n){
                k =2 ;
            }
            while(k<=star){
                System.out.print("* ");
                k++;
            }
            row++;
            space -= 2;
            star ++;
            System.out.println();


        }
    }
}
