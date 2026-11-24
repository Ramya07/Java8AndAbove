package org.example.Lesson3_FunctionalInterface;

import org.example.Model.Student;

import java.util.Arrays;
import java.util.function.Supplier;

public class SupplierRealUsecase {
    static void main(String[] args) {
        Supplier<Student> studentSupplier = () -> {
            Student student1 = new Student("Ramya",12,4,"Female", Arrays.asList("working", "cooking", "going to dunkin", "staying home"));
            return  student1;
        };

        System.out.println(studentSupplier.get());
    }
}
