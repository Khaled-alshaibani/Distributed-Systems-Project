
package serverrmi;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import rmi.HelloInterface;


public class HelloImpl extends UnicastRemoteObject implements HelloInterface {
    HelloImpl() throws RemoteException {}
    @Override
    public int sum(int n1,int n2) throws RemoteException
    {
        return n1+n2;
    }
    
}
