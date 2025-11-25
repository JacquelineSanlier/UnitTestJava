package de.jacqui;

public class WaterTank {
  private int waterInTank;

  public WaterTank(int waterInTank) {
    this.waterInTank = waterInTank;
  }

  public boolean hasEnoughWater(int amountToBeUsed) {
    return waterInTank >= amountToBeUsed;
  }

  public void useWaterTank(int amountToBeUsed) {
    this.waterInTank -= amountToBeUsed;
  }

  public int getWaterInTank() {
    return waterInTank;
  }

  public void setWaterInTank(int waterInTank) {
    this.waterInTank = waterInTank;
  }
}
