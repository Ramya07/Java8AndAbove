package org.example.Lesson7_Streams;

import org.example.Model.Student;
import org.example.Model.StudentMockObj;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamExample {

    static void main(String[] args) {

        Map<String, List<String>> studentMap = StudentMockObj.getAllStudents()
                           .stream()
                           .peek(System.out::println) //peek is to debug the stream pipeline
                           .filter(student -> student.getGradeLevel()>4)
                           .collect(Collectors.toMap(Student::getName, Student::getActivities));

        /*
        Common terminal operations
        Terminal            operation	                                Return type
        collect()	        Collect elements into List, Map, Set, etc.	container
        toList()	        Convert Stream into List	                List
        forEach()	        Iterate through elements	                void
        forEachOrdered()	Iterate in encounter order	                void
        count()	            Count elements	                            long
        min()	            Find minimum element	                    Optional
        max()	            Find maximum element	                    Optional
        findFirst()	        Find first element	                        Optional
        findAny()	        Find any element	                        Optional
        anyMatch()	        Check whether any element matches	        boolean
        allMatch()	        Check whether all elements match	        boolean
        noneMatch()	        Check whether no elements match	            boolean
        reduce()	        Combine elements into one result	        Result
        toArray()	        Convert Stream into array	                Array
         */
        System.out.println(studentMap);
    }
}
