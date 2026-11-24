package org.example.Lesson3_FunctionalInterface;

import java.util.Comparator;
import java.util.function.BinaryOperator;

public class BinaryOperatorRealUsecase {
    static void main(String[] args) {

        Comparator<Integer> cm = (Integer c,Integer c1) -> c.compareTo(c1);
        BinaryOperator<Integer> num = (nn, ss) -> nn * ss;
        System.out.println(num.apply(10, 20));
        BinaryOperator<Integer> maxB = BinaryOperator.maxBy(cm);
        System.out.println(maxB.apply(20,30));

    }
}
