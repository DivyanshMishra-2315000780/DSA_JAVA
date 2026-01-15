package Pattern_Printing;

import java.util.Scanner;

public class Patteren_Hard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int star = 1;
        int rows = 1;
        int space = n-1;
        int val = 1;
        while (rows<=2*n-1){
            int i =1;
            while (i<=space){
                System.out.print("\t");
                i++;
            }
            int j =1;
            int p =val;
            while (j<=star){
                System.out.print(p+"\t");
                if(j<=star/2){
                    p++;
                }else {
                    p--;
                }
                j++;
            }
            if(rows<n){
                star+=2;
                space--;
                val++;
            }else {
                star-=2;
                space++;
                val--;
            }
            rows++;
            System.out.println();
        }
    }
}
