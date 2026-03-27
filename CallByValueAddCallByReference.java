package com.Method;

public class CallByValueAddCallByReference {
    public static  void change(int meranumber){
          meranumber=10;
    }
    static void main() {
        int x=5;
        System.out.println(x);
        change(x);
        System.out.println(x);
    }
}
