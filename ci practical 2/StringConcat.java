import java.rmi.Remote;
import java.rmi.RemoteException;

public interface StringConcat extends Remote {
    // Method signature for concatenating two strings
    String concatStrings(String str1, String str2) throws RemoteException;
}
 
