package Pattern_Printing;

import java.util.Scanner;

public class Pattern_29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int star = 1;
        int space = n-1;
        int rows = 1;
        while(rows<=n){
            int i =1;
            while(i<=space){
                System.out.print("\t");
                i++;
            }
            int j =1;
            while(j<=star){
                if(j>1&&j<star){
                    System.out.print("0\t");
                }else {
                    System.out.print(rows + "\t");
                }
                j++;
            }
            rows++;
            star+=2;
            space--;
            System.out.println();

        }
    }
}
