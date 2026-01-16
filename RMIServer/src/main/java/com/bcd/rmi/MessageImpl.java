package com.bcd.rmi;

import com.bcd.rmi.clinet.Message;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class MessageImpl extends UnicastRemoteObject implements Message {
    protected MessageImpl() throws RemoteException {

    }

    @Override
    public String hello(String name) throws RemoteException {
        return "Hello, " + name + "!";
    }
}
