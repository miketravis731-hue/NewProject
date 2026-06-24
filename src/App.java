import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("ENTER PRICE OF ITEM 1: ");
        float item1 = scanner.nextFloat();

        System.out.print("ENTER PRICE OF ITEM 2: ");
        float item2 = scanner.nextFloat();

        System.out.print("ENTER PRICE OF ITEM 3: ");
        float item3 = scanner.nextFloat();
        
        float total = item1 + item2 + item3;

        System.out.println();
        System.out.println("Total: " + total);

        scanner.nextLine();
        System.out.print("Do you have a membership card? (yes/no): ");
        String membership = scanner.next();

    

        float discount = 0;

        if (membership.equals("yes")) {
            if (total >= 1000) {
                discount = total * 0.20f;
            } else if (total >= 500) {
                discount = total * 0.10f;
            } else {
                discount = total * 0.05f;
            }
        } else {
            if (total >= 1000) {
                discount = total * 0.10f;
            } else if (total >= 500) {
                discount = total * 0.05f;
            } else {
                discount = 0;
            } 
        }

        float finalPrice = total - discount;

        System.out.println("______________________________");
        System.out.println("ORIGINAL PRICE: " + total);
        System.out.println("DISCOUNT:       " + discount);
        System.out.println("FINAL PRICE:    " + finalPrice);
        System.out.println("______________________________");

    }
}