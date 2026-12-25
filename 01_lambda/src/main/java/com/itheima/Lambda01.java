package com.itheima;

import java.util.function.IntBinaryOperator;
import java.util.function.IntPredicate;

public class Lambda01 {
    public static void main(String[] args) {
//        new Thread(new Runnable() {
//            @Override
//            public void run() {
//                System.out.println("Ran运行了");
//            }
//        }).start();

//        new Thread(() -> {System.out.println("Ran运行了");}).start();

//        int i = calculateNum(new IntBinaryOperator() {
//            @Override
//            public int applyAsInt(int left, int right) {
//                return left + right;
//            }
//        });

//        int i = calculateNum((int left,int right) -> {return left + right;});

//        printNum(new IntPredicate() {
//            @Override
//            public boolean test(int value) {
//                return value%2==0;
//            }
//        });

        printNum((int value) -> {
                return value%2==0;
        });


        System.out.println();
    }
    public static int calculateNum(IntBinaryOperator operator){
        int a=10,b=20;
        return operator.applyAsInt(a,b);
    }

    public static void printNum(IntPredicate predicate){
        int[] arr = {1,2,3,4,5,6,7,8,9};
        for (int i : arr) {
            if(predicate.test(i)){
                System.out.println(i);
            }
        }
    }

}
