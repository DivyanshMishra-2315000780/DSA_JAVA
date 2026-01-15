package Operators_and_Variables;

public class INC_DEC {
    public static void main(String[] args) {
        int a =9;
        System.out.println(a++);
        System.out.println(a);
        a++;// a=a+1 //Post Inc
        ++a;// a=a+1 //Pre Inc

        int b =7;
//        b--;// b=b-1;//Post dec
//        --b;// b=b-1;//Pre dec
        b--;
        System.out.println(b);
        System.out.println(b--);
        System.out.println(b);
        a=9;
        b=8;
        int c = a++ - b++ - b-- + a++;
        System.out.println(c);

        int x=11;
        System.out.println(++x);
        System.out.println(x);

        a=6; b=5;
        c=a++ + ++a - --b + ++b - b--;
        System.out.println(c);

    }
}
