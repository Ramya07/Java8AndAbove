package org.example.Lesson6_LocalVariablesInLambda;

import java.util.function.Consumer;

public class LocalVariableinLambdaEx {

    static int j = 10;

    static void main(String[] args) {

        Integer i1 =10;


        // cannot use the local variable name in the lambda parameter
        Consumer<Integer> integerConsumer = i -> System.out.println(i*2); //It says i1 is already defined in this scope
        Consumer<Integer> integerConsumer1 = i -> {
            i=3;
            //i1 = 20;
            j=12;
            System.out.println(i* i1 * 10);
             //i1=30;  //variale used in Lambda should be final or effectively final
        };

        // i1= 30; //variale used in Lambda should be final or effectively final
        integerConsumer.accept(10);
        integerConsumer1.accept(100);
        System.out.println(i1);
    }
}
