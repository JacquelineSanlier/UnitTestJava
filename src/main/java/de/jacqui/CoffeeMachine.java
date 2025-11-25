package de.jacqui;

public class CoffeeMachine {
  private final WaterTank waterTank;
  private final BeanContainer beanContainer;

  public CoffeeMachine(WaterTank waterTank, BeanContainer beanContainer) {
    this.waterTank = waterTank;
    this.beanContainer = beanContainer;
  }


  //Ich habe vier simple Methoden geschrieben, welche unterschiedliche Rückgabewerte haben, auf die wir Testen können

  //Methode 1: Rückgabe String
  public String makeCoffee(int amountWater, int amountBeans) {
    if (!canMakeCoffee(amountWater, amountBeans)) {
      return "Nicht genug Ressourcen";
    }

    useResources(amountWater, amountBeans);
    return "Kaffee wird gekocht";
  }

  //Methode 2: Rückgabe bool
  public boolean canMakeCoffee(int waterNeeded, int beansNeeded) {
    return waterTank.hasEnoughWater(waterNeeded) && beanContainer.hasEnoughBeans(beansNeeded);
  }

  //Methode 3: Exceptions
  public void validateResources(int waterNeeded, int beansNeeded) {
    if (!waterTank.hasEnoughWater(waterNeeded)) {
      throw new IllegalStateException("Nicht genug Wasser");
    }
    if (!beanContainer.hasEnoughBeans(beansNeeded)) {
      throw new IllegalStateException("Nicht genug Bohnen");
    }
  }

  //Methode 4: Aufruf anderer Methoden
  public void useResources(int waterNeeded, int beansNeeded) {
    waterTank.useWaterTank(waterNeeded);
    beanContainer.useBeans(beansNeeded);
  }

}
