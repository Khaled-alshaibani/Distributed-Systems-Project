
package clientrmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import rmi.HelloInterface;


public class ClientRMI {

   
    public static void main(String[] args) throws Exception
    {
            HelloInterface obj = null;
            Registry regi = LocateRegistry.getRegistry("localhost", 4000);
            obj = (HelloInterface) regi.lookup("//localhost:4000/SumService");
            System.out.println(obj.sum(157789,10));
     
            
    }
}
