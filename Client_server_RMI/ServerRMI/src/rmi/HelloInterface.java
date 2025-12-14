package rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;


public interface HelloInterface extends Remote {
    public int  sum(int n1,int n2) throws RemoteException;
}
                                   