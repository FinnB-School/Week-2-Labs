import java.util.Scanner;

public class MetersToFeet {

   public static double convert (double meters)
   {
      return meters * 3.28;
   }
   
   public static void main(String[] args) {
      double meters, feet;
      Scanner scnr = new Scanner(System.in);

      meters = scnr.nextDouble();
      MetersToFeet m2Ft = new MetersToFeet();
      feet=m2Ft.convert(meters);
      System.out.printf("%.2f", feet);
   }
}
