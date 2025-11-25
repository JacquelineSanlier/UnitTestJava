package de.jacqui;

public class BeanContainer {
  private int beansInContainer;

  public BeanContainer(int beansInContainer) {
    this.beansInContainer = beansInContainer;
  }

  public boolean hasEnoughBeans(int amountToBeUsed) {
    return beansInContainer >= amountToBeUsed;
  }

  public void useBeans(int amountToBeUsed) {
    this.beansInContainer -= amountToBeUsed;
  }

  public int getBeansInContainer() {
    return beansInContainer;
  }

  public void setBeansInContainer(int beansInContainer) {
    this.beansInContainer = beansInContainer;
  }
}
