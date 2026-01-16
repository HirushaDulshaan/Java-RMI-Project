# Java RMI Project

This is a **Java RMI (Remote Method Invocation) project** consisting of a server and a client.  
The project demonstrates how to create a basic RMI application in Java, where the client can invoke methods on the remote server.

## Project Structure

```text
Java-RMI-Project/
├── RMIClient/
│   └── src/main/java/com/bcd/rmi/... (client code)
│
├── RMIServer/
│   └── src/main/java/com/bcd/rmi/... (server code)
└── README.md
```


- **RMIServer**: Contains the server-side implementation of the RMI service.
- **RMIClient**: Contains the client-side code that connects to the server and invokes remote methods.

## Prerequisites

- Java JDK 17+ installed
- Maven or any build tool 
- IDE like IntelliJ IDEA or Eclipse (recommended)

## How to Run

### 1. Start the RMI Server
1. Navigate to the server directory:
   ```bash
    cd RMIServer/src/main/java
2. Compile the server code:
   ```bash
    javac com/bcd/rmi/*.java
3.  Start the server:
    ```bash
    java com.bcd.rmi.RMIServer
##
### 2. Run the RMI Client
1. Open a new terminal and navigate to the client directory:
   ```bash
    cd RMIClient/src/main/java
2. Compile the client code:
   ```bash
    javac com/bcd/rmi/*.java

3.  Run the client:
    ```bash
    java com.bcd.rmi.RMIClient

## Features 
- Simple RMI communication between client and server.
- Example of Remote interface and UnicastRemoteObject usage.
- Demonstrates basic client-server architecture in Java.

## Notes

- Make sure the server is running before starting the client.

- Both client and server must use the same RMI registry port.
