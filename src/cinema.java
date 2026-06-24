import java.util.Scanner;

public class cinema {
    public static void main(String[] args) throws Exception {

        // Scanner scanner = new Scanner(System.in);

        // int Cpin = 1234;
        // double balance = 5000.00;

        // System.out.print("ENTER PIN: ");
        // int Epin = scanner.nextInt();

        // if (Epin == Cpin) {
        //     System.out.println("Login Successful");
        //     System.out.println("Current Balance: " + balance);

        //     System.out.println("");

        //     System.out.print("Enter amount to withdraw: ");
        //     double amount = scanner.nextDouble();

        //     if (amount <= balance) {
        //         balance = balance - amount;

        //         System.out.print("Current Balance " + balance); 
        //         System.out.println("Transanction successful!");


            Scanner scanner = new Scanner(System.in);

            int numOne;
            int numTwo;
            int result;

            System.out.print("ENTER FIRST NUMBER: ");
            numOne = scanner.nextInt();
            
            System.out.print("ENTER SECOND NUMBER: ");
            numTwo = scanner.nextInt();

            result = numOne + numTwo;

            System.out.print(numOne + " + " + numTwo + " = " + result);






        
    }
}
