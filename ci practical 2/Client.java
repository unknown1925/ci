import java.rmi.Naming;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            // Look up the remote object from the registry
            StringConcat stub = (StringConcat) Naming.lookup("rmi://localhost/StringConcatService");
            
            Scanner scanner = new Scanner(System.in);
            
            // Get user input
            System.out.print("Enter the first string: ");
            String string1 = scanner.nextLine();
            
            System.out.print("Enter the second string: ");
            String string2 = scanner.nextLine();
            
            // Invoke the remote method
            String result = stub.concatStrings(string1, string2);
            
            System.out.println("Result from server: " + result);
            
            scanner.close();
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
