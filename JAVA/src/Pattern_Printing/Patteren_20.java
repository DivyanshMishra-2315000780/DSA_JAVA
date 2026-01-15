package Pattern_Printing;

import java.util.Scanner;

public class Patteren_20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rows = 1;
        int space1 = n / 2;
        int space2 = -1;
        while (rows <= n) {
            int i = 1;
            while (i <= space1) {
                System.out.print("  ");
                i++;
            }

            System.out.print("* ");
            int j = 1;
            while (j <= space2) {
                System.out.print("  ");
                j++;
            }
            if (rows >= 2 && rows < n) {
                System.out.print("* ");
            }
                if (rows <= n / 2) {
                    space1--;
                    space2 += 2;
                } else {
                    space1++;
                    space2 -= 2;
                }
                rows++;
                System.out.println();
            }
        }
}
