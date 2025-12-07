package com.quiz.server.rmi;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
public class ServerRmiMain {
    public static void main(String[] args) throws Exception{
        try {
            LocateRegistry.createRegistry(1099);
        } catch(Exception e) { System.out.println("Registry already started"); }
        RMIQuizServiceImpl impl = new RMIQuizServiceImpl();
        Registry r = LocateRegistry.getRegistry();
        r.rebind("QuizService", impl);
        System.out.println("RMI QuizService bound and ready...");
    }
}