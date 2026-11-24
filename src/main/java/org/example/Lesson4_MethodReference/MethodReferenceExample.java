package org.example.Lesson4_MethodReference;

import java.util.function.Consumer;
import java.util.function.Function;

public class MethodReferenceExample {
    static void main(String[] args) {
        /*
            1. ClassName::instance-methodName
            2. ClassName::static-methodName
            3. Instance::methodName

            Code	Type
            String::toUpperCase	ClassName::instanceMethod
            Integer::parseInt	ClassName::staticMethod
            System.out::println	Instance::instanceMethod
            name::length	    Instance::instanceMethod
         */

        Function<String,String> stringFunction = name -> name.toUpperCase();
        Function<String, String> methodRef = String::toUpperCase;

        System.out.println(stringFunction.apply("ramya"));
        System.out.println(methodRef.apply("ramya"));

        Consumer<String> consumer = name -> System.out.println(name);
        Consumer<String> consumer1 = System.out::println;

        consumer.accept("ramya");
        consumer1.accept("ramya");


    }
}
