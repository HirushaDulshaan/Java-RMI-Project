package com.bcd.rmi;

import com.bcd.rmi.clinet.StudentService;
import com.bcd.rmi.model.Student;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

public class StudentServiceImpl extends UnicastRemoteObject implements StudentService {

    protected StudentServiceImpl() throws RemoteException {
    }

    @Override
    public List<Student> getStudents() throws RemoteException {
        return List.of(
                new Student(1, "Alice", "colombo","0771234567"),
                new Student(2, "Bob", "galle","0781234567"),
                new Student(3, "Charlie", "kandy","0791234567")
        );
    }
}
