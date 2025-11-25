package de.jacqui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CoffeeMachineIntegrationTest {
  /*
  Naming convention: Given (Input), When (Action), Then (Output)
  Beispiel: wenn ich einer Methode namens "prüfeGeradeZahl" einen Wert von 10 übergebe, und sie dann den bool "true" ausgeben sollte:
  givenValue10_whenPrüfeGeradeZahl_thenReturnTrue;

  - Pro Test wird nur EIN FALL abgedeckt

  - Als generelle Regel sollten 80% des Codes von Tests abgedeckt werden

  Vorteile:
  - Simuliert die Art und Weise wie die Software tatsächlich nachher produktiv läuft
  - Testet das Verhalten von Klassen miteinander
  - für kleine Projekte sind Mocks overkill

  Nachteile:
  - Veränderungen in einer Klasse können die Tests kaputt machen, auch wenn die Grundfunktion sich nicht verändert hat
  - Objekte und Datenbanken etc. müssen initialisiert werden
  - bei Test Fehlern weiß man nicht unbedingt sofort, welche Klasse den Fehler ausgelöst hat

  */


  //Welche Klassen brauchen wir?
  WaterTank waterTank;
  BeanContainer beanContainer;
  CoffeeMachine coffeeMachine;


  //wird vor jedem Test durchgeführt
  @BeforeEach
  void setUp() {
    waterTank = new WaterTank(20);
    beanContainer = new BeanContainer(20);
    coffeeMachine = new CoffeeMachine(waterTank, beanContainer);
  }

  @Test
  void givenEnoughWaterAndBeans_whenCheckingAbilityToMakeCoffee_thenReturnTrue(){
    boolean result = coffeeMachine.canMakeCoffee(10,10);

    assertTrue(result);
  }

  //Schreibe hier einen Test mit nicht genug Wasser und Bohnen:


  @Test
  void givenNotEnoughWater_whenValidatingResources_thenThrowException() {
    // Hier sollte eine Exception geworfen werden, da wir die Methode mit 1000 benötigtem Wasser aufrufen, aber nur 20
    // im Tank haben.
    // Erster Teil, es geht um eine Exception von einem bestimmten Typ (gleicher Exception Typ wie in der Methode + .class)
    // Zweiter Teil, lambda (wenn diese Methode mit diesen Parametern aufgerufen wird)
    assertThrows(IllegalStateException.class,
        () -> coffeeMachine.validateResources(1000, 10));
    //Dann wird die Methode mit den Parametern aufgerufen und sollte eine Exception werfen
  }


  @Test
  void givenEnoughWaterAndBeans_whenValidatingResources_thenThrowNoException() {
    //Man kann auch Überprüfen das mit gültigen Werten KEINE Exception geworfen wird
    //Dafür lässt man den Exception Typ .class weg
    assertDoesNotThrow(() -> coffeeMachine.validateResources(10, 10));
  }

  @Test
  void givenEnoughResources_whenMakingCoffee_thenReturnSuccessAndUseResources() {
    //Hier wird eine Methode die einen String zurückgibt aufgerufen und gespeichert
    String result = coffeeMachine.makeCoffee(10,10);

    //Hier vergleichen wir den gespeicherten String mit dem erwarteten Wert
    assertEquals("Kaffee wird gekocht",result);
    //Da wir mit 20 Wassereinheiten gestartet haben und 10 genutzt haben, prüfen wir, ob jetzt noch 10 im Tank sind
    assertEquals(10, waterTank.getWaterInTank());
    //genau so für die Bohnen
    assertEquals(10, beanContainer.getBeansInContainer());
  }

  @Test
  void givenNotEnoughResources_whenMakingCoffee_thenErrorMessage() {
    //Prüfe hier, dass ein Fehler String erscheint, wenn nicht genug Ressourcen vorhanden sind:

  }
}
