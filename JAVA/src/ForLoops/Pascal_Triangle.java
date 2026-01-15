package ForLoops;

import java.util.Scanner;

public class Pascal_Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rows = 1;
        int star = 1;
        while(rows<=n){
            int i =1;
            while(i<=star){
                System.out.print("* ");
                i++;
            }
            rows++;
            star++;
            System.out.println();
        }
    }
}
