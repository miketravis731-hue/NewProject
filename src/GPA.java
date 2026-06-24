import java.util.Scanner;

public class GPA {
  public static void main(String[] args) throws Exception {


    Scanner scanner = new Scanner(System.in);

    System.out.print("MATH: ");
    float math = scanner.nextFloat();
    
    System.out.print("SCIENCE: ");
    float sci = scanner.nextFloat();
    
    System.out.print("ENGLISH: ");
    float eng = scanner.nextFloat();
    
    System.out.print("FILIPINO: ");
    float fil = scanner.nextFloat();

    float average = (math + sci + eng + fil) / 4;

    System.out.println();
    System.out.print("Average: " + average);
    System.out.println();
    
    
    
    if (average > 100){
      System.out.print("INVALID GRADE!");
    }else if (average >= 98) {
      System.out.println("WITH HIGHEST HONORS.");
    } else if (average >= 95) {
      System.out.println("WITH HIGH HONORS.");
    } else if (average >= 90) {
      System.out.println("WITH HONORS.");
    } else if (average >= 75) {
      System.out.println("PASSSED.");
    
    
  }
  scanner.close();
}
}


