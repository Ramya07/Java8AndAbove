package org.example.Lesson7_Streams;

import org.example.Model.Student;
import org.example.Model.StudentMockObj;

import java.util.Comparator;

public class StreamWithCustomSorting {
    static void main(String[] args) {

        System.out.println(StudentMockObj.getAllStudents().stream().sorted(Comparator.comparing(Student::getGender)).toList());
        System.out.println(StudentMockObj.getAllStudents().stream().sorted(Comparator.comparing(Student::getGradeLevel).reversed()).toList());


    }
}
