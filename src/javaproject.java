import java.util.Scanner;

  public class javaproject {
    public static void main(String[] args) {

      // String Username[] = {"hanni","hyein","haerin"};

    // Username[0] = "minji";
    // System.out.println(Username[0]);

    // for (String name : Username){
    // System.out.println(name);

     String username = "Toma";
    String password = "Toma123";

    Scanner scan = new Scanner(System.in);

    System.out.print("ENTER USERNAME: ");
    String user = scan.nextLine();

    System.out.print("ENTER PASSWORD: ");
    String pass = scan.nextLine();

    if (user.equals(username) && pass.equals(password)) {
    System.out.println("WELCOME!");
    } else {
    System.out.println("ACCESSS DENIED.");
    }


   }
}
