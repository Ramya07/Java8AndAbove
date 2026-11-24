package org.example.Lesson3_FunctionalInterface;

import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

public class UnaryRealUseCase {

    static void main(String[] args) {

        UnaryOperator<String> name = n -> n.toUpperCase();

        System.out.println(name.apply("maya"));
    }
}
