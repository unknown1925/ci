import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.Naming;

public class Server extends UnicastRemoteObject implements StringConcat {

    // Constructor required by UnicastRemoteObject
    protected Server() throws RemoteException {
        super();
    }

    // The actual remote computation logic
    @Override
    public String concatStrings(String str1, String str2) throws RemoteException {
        System.out.println("Client requested concatenation for: '" + str1 + "' and '" + str2 + "'");
        return str1 + str2;
    }

    public static void main(String[] args) {
        try {
            // Start the RMI registry on the default port 1099
            LocateRegistry.createRegistry(1099);
            
            // Create an instance of the server
            Server server = new Server();
            
            // Bind the server instance to the registry with a unique name
            Naming.rebind("rmi://localhost/StringConcatService", server);
            
            System.out.println("RMI Server is ready and waiting for requests...");
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
