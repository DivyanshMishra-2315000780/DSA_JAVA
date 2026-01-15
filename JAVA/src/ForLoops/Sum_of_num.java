package ForLoops;

import java.util.Scanner;

public class Sum_of_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        while(n>0){
            int a = n%10;
            count += a;
             n /= 10;

        }
        System.out.println(count);

    }
}
