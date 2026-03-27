package com.Method;

import java.util.Scanner;

public class BuiltInMethods {

    static void main() {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();
        int n4 = sc.nextInt();
        System.out.println(Math.max(n1, Math.max(n2, Math.max(n3, n4))));
        System.out.println(Math.floor(3.9));
        System.out.println(Math.ceil(3.8));
        System.out.println(Math.PI);
        System.out.println(Math.sqrt(64));
        System.out.println(Math.cbrt(8));
        System.out.println(Math.pow(2,3));
        System.out.println(Math.pow(2.5,3.5));
        System.out.println(Math.pow(-3,-3));

    }

}
