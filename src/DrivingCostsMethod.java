import java.util.Scanner;

public class DrivingCostsMethod {

   public double drivingCost(double drivenMiles, double milesPerGallon, double dollarsPerGallon)
   {
      double finalCost, totalFuel;
      totalFuel = drivenMiles / milesPerGallon;
      finalCost = totalFuel * dollarsPerGallon;
      return finalCost;
   }
   
   public static void main(String[] args) {
      double milesPerGallon, dollarsPerGallon;
      Scanner scnr = new Scanner(System.in);

      milesPerGallon = scnr.nextDouble();
      dollarsPerGallon = scnr.nextDouble();

      DrivingCostsMethod costs = new DrivingCostsMethod();

      System.out.printf("%.2f ", costs.drivingCost(10.0, milesPerGallon, dollarsPerGallon));
      System.out.printf("%.2f ", costs.drivingCost(50.0, milesPerGallon, dollarsPerGallon));
      System.out.printf("%.2f%n", costs.drivingCost(400.0, milesPerGallon, dollarsPerGallon));

   }
}
