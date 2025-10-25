package nz.ac.auckland.se283;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ConvertUnitsIntegrationTest {

  @Test
  public void convertUnits_whenMeters_returnsCorrectCentimetersValue() {
    // Arrange
    UnitConverter unitConverter = new UnitConverter();
    DistanceSystem system = new DistanceSystem(unitConverter);
    double meters = 5.0;

    // Act
    double actualCentimeters = system.metersToCentimeters(meters);
    double expectedCentimeters = UnitConverter.CONVERSION_CENTIMETERS * meters;

    // Assert
    assertEquals(expectedCentimeters, actualCentimeters, 0.01);
  }
}
