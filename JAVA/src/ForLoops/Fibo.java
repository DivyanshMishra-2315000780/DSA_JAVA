package ForLoops;

import javax.script.ScriptContext;
import java.util.Scanner;

public class Fibo {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int a =0;
        int b=1;
        int c ;
        for(int i =1;i<=n;i++){
            System.out.println(a);
            c = a+b;
            a = b;
            b=c;
        }
        System.out.println(a);
    }
}
