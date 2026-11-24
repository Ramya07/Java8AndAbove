package org.example.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListExample {

    static int i =0;

    static void main(String[] args) {

        List<String> names = Arrays.asList("test","code","list");

        names.forEach(s ->{
            System.out.println(s);

            names.add("new"+ i++);
        });


    }
}
