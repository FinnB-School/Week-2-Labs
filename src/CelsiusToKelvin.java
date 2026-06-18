import java.util.Scanner;

public class CelsiusToKelvin {

   public static double convert (double degreesCelsius)
   {
      /*
      Note, I have a Bachelor's in Meteorology and I learned that we often convert with
      273.16 instead of 273.15. But for the purposes of this program (And satisfying the
      Zybook requirements) I used 273.15.
       */
      return degreesCelsius + 273.15;
   }
   
   public static void main(String[] args) {
      double tempCelsius, tempKelvin;
      Scanner scnr = new Scanner(System.in);

      tempCelsius = scnr.nextDouble();
      CelsiusToKelvin c2K = new CelsiusToKelvin();
      tempKelvin = c2K.convert(tempCelsius);
      System.out.printf("%.2f", tempKelvin);
   }
}
