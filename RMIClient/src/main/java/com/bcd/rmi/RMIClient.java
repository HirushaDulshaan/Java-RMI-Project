package com.bcd.rmi;

import com.bcd.rmi.clinet.StudentService;
import com.bcd.rmi.model.Student;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class RMIClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 6666);

            String[] list = registry.list();
            for (String s : list) {
                System.out.println(s);
            }

            StudentService studentService =
                    (StudentService) registry.lookup("Student_Service");

            List<Student> students = studentService.getStudents();

            students.forEach(student ->
                    System.out.println(
                            "ID: " + student.getId() +
                                    ", Name: " + student.getName() +
                                    ", Contact: " + student.getContact()
                    )
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
