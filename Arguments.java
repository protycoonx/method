package com.Method;

public class Arguments {
    static void add(int a,int b,int c) {//parameters
        if(a>b && a>c){
            System.out.println(a);
        }
        else if(b>c){
            System.out.println(b);
        }
        else{
            System.out.println(c);
        }

    }
    static void main() {
        add(01,40,40);//args
    }
}
