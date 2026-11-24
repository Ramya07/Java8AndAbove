package org.example.Lesson7_Streams;

import org.example.Model.Student;
import org.example.Model.StudentMockObj;

import java.util.List;
import java.util.stream.Stream;
//import static java.util.stream.Collectors.toList; ----- Static import
import static java.util.stream.Collectors.toSet;

public class StreamsOperations {
    static void main(String[] args) {

        List<Student> students = StudentMockObj.getAllStudents();

        //MAP Example
        System.out.println(students.stream() //Stream<Student>
                                   .map(student -> student.getName()) //Stream<String>
                                   .map(String::toUpperCase)
                                   //.collect(Collectors.toSet()));
                                    .collect(toSet())); //using static toSet method

       //FlatMap Example
        System.out.println(students.stream() //Stream<Students>
                                   .map(Student::getActivities) //Stream<List<String>>
                                   .flatMap(List::stream) //Stream<String>
                                   .toList());

        //Distinct/Count/Sorted Example
        System.out.println(students.stream().map(Student::getActivities).flatMap(List::stream).distinct().sorted().count());

    }

}
