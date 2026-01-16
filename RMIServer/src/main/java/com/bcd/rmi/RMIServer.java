package com.bcd.rmi;

import java.rmi.AlreadyBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIServer {
    public static void main(String[] args) {
        try {
            Registry registry =LocateRegistry.createRegistry(6666);
            registry.bind("Message_Service", new MessageImpl());
            registry.rebind("Student_Service", new StudentServiceImpl());

            System.out.println("RMI Server is running...");
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        } catch (AlreadyBoundException e) {
            throw new RuntimeException(e);
        }

    }
}
