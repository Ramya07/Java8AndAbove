package org.example.Lesson7_Streams;

import org.example.Model.StudentMockObj;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StreamReduce {
    static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(100,300,10,0,-10);

        System.out.println(
                numbers.stream().
                        peek(System.out::println)
                        .reduce(1, (numb, numb1) -> {  //identity is 0 or 1
                            int k = numb + numb1;
                            System.out.println("k="+k);
                            return k;
                        })
                        );

        //without identity, this returns optional
        System.out.println(
                numbers.stream().
                        peek(System.out::println)
                        .reduce( (numb, numb1) -> {  //identity is 0 or 1
                            int k = numb + numb1;
                            return k;
                        }).isPresent()
        );

        //RealTime example
        System.out.println(StudentMockObj.getAllStudents().stream().reduce((student, student2) -> {
            if (student.getGradeLevel() > student2.getGradeLevel())
                    return student;
            else
                return student2;
        }));



    }
}
