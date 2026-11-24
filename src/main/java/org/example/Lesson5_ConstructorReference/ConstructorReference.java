package org.example.Lesson5_ConstructorReference;

import org.example.Model.Student;

import java.util.function.Function;
import java.util.function.Supplier;

public class ConstructorReference
{
    static void main(String[] args) {
        Supplier<Student> studentSupplier = Student::new;
        Supplier<Student> studentSupplier1 = ()-> {
            Student stud = new Student();
            return  stud;
        };

        Function<String, Student> stringStudentFunction = Student::new;

        Function<String, Student> stringStudentFunction1 = name -> {
            Student stud = new Student();
            stud.setName(name);
            return stud;
        };

        // This is  applicable only for FunctionalInterface Student stud3 = Student::new;

        System.out.println(studentSupplier.get());
        System.out.println(studentSupplier1.get());

        System.out.println(stringStudentFunction.apply("test1"));
        System.out.println(stringStudentFunction.apply("test2"));

    }
}
