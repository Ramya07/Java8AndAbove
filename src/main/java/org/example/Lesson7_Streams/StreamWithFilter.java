package org.example.Lesson7_Streams;

import org.example.Model.StudentMockObj;

public class StreamWithFilter {
    static void main(String[] args) {
        System.out.println(StudentMockObj.getAllStudents().stream().filter(student -> student.getGender().equals("Female")).toList());
    }
}
