package serverrmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;


public class ServerRMI {
    
    public static void main(String[] args) throws Exception
    {
            Registry reg = LocateRegistry.createRegistry(4000);
            HelloImpl obj = new HelloImpl();
            reg.bind("//localhost:4000/SumService", obj);
            System.out.println("Calculating sent number, sending it to the client.....");
       
    }
}
