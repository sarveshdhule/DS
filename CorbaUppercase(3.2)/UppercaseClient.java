import UpperModule.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import java.util.Scanner;

class UppercaseClient {

    public static void main(String args[]) {

        try {

            ORB orb = ORB.init(args, null);

            org.omg.CORBA.Object objRef =
                    orb.resolve_initial_references("NameService");

            NamingContextExt ncRef =
                    NamingContextExtHelper.narrow(objRef);

            Uppercase obj =
                    UppercaseHelper.narrow(
                            ncRef.resolve_str("Uppercase"));

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter String: ");

            String input = sc.nextLine();

            String result = obj.upper_string(input);

            System.out.println(
                    "Uppercase String: " + result);

        } catch (Exception e) {

            System.out.println("Error: " + e);
        }
    }
}