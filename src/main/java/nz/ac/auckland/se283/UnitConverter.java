package nz.ac.auckland.se283;

public class UnitConverter {

  private static final int CONVERSION_CENTIMETERS = 100;

  // converts meters to centimeters
  public double metersToCentimeters(double meters) {
    return meters * CONVERSION_CENTIMETERS;
  }
}
