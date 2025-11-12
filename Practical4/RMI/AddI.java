package Practical4.RMI;

import java.rmi.*;

public interface AddI  extends Remote{
     int add(int a, int b) throws RemoteException;    
}
   
