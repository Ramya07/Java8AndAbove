package org.example.Lesson3_FunctionalInterface;

import org.example.Model.Student;
import org.example.Model.StudentMockObj;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Predicate;

public class BiFunctionRealUseCase {

    static void main(String[] args) {

        BiFunction<List<Student>, Predicate<Student>, Map<String, Double>> studfun = (students, doublePredicate) -> {
            Map<String, Double> studmap = new HashMap<>();

            students.forEach(student -> {
                if (doublePredicate.test(student)) {
                    studmap.put(student.getName(), student.getGpa());
                }
            });

            return studmap;
        };

        System.out.println(studfun.apply(StudentMockObj.getAllStudents(),PredicateRealUseCase.p1));
    }
}
