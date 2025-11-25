package de.jacqui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/*
MOCKING: Wenn die einzelnen Klassen groß und Komplex sind, Datenbankabfragen oder andere Dependencies existieren, kann
man auf mocks ausweichen. Das heißt, die Methoden der gemockten Klassen werden NICHT tatsächlich aufgerufen, sondern
du selber sagst, was ein Methodenaufruf zurückgibt.

Vorteile:
- Die zu testende Klasse ist isoliert
- Du musst dich SEHR GUT mit deinem Code auskennen
- Du kannst überprüfen welche Methoden wie oft und mit welchen Werten aufgerufen werden
- In größeren Projekten schnell und zielstrebig

Nachteile:
- Testergebnisse können wertlos sein, wenn du einen Fehler in der Logik der zurückzugebenden Werte der anderen Klassen
gemacht hast
- Mocks verhalten sich nicht wie echte Objekte, daher kann man die falschen Sachen testen

 */

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class CoffeeMachineMockTest {

  //welche Klassen wollen wir mocken?
  @Mock WaterTank waterTank;
  @Mock BeanContainer beanContainer;

  CoffeeMachine coffeeMachine;

  @BeforeEach
  void setup() {
    coffeeMachine = new CoffeeMachine(waterTank, beanContainer);
  }

  @Test
  void givenNotEnoughWater_whenValidatingResources_thenThrowException() {
    //da wir hier nicht auf den echten Wassertank zugreifen, müssen wir den Methodenaufruf UND den Rückgabewert simulieren
    //when -> Methodenaufruf, then -> Rückgabewert
    when(waterTank.hasEnoughWater(10)).thenReturn(false);
    when(beanContainer.hasEnoughBeans(10)).thenReturn(true);

    //Hier sollte eine Exception geworfen werden
    // vom Typ: gleicher Exception Typ wie in der Methode .class
    // lambda: wenn diese Methode mit diesen Parametern aufgerufen wird
    assertThrows(IllegalStateException.class,
        () -> coffeeMachine.validateResources(10, 10));

    //Dieser Methodenaufruf passiert tatsächlich und sollte dann eine Exception werfen, damit der Test funktioniert
  }

  @Test
  void givenNotEnoughBeans_whenValidatingResources_thenThrowException() {
    //Probiere hier das Gleiche mit zu wenig Bohnen:
  }

  @Test
  void givenEnoughResources_whenValidatingResources_thenNoException() {
    when(waterTank.hasEnoughWater(10)).thenReturn(true);
    when(beanContainer.hasEnoughBeans(10)).thenReturn(true);

    //Wir können genauso gut überprüfen, dass KEINE Exception geworfen wird mit assertDoesNotThrow gefolgt vom
    // Aufruf der Methode, ohne die Nennung des Typs der Exception
    assertDoesNotThrow(() -> coffeeMachine.validateResources(10, 10));
  }

  @Test
  void givenResources_whenUsingResources_thenMethodsAreCalled() {
    coffeeMachine.useResources(10, 5);

    //Hier prüfen wir das die Methoden des Wassertanks und des Bohnencontainers, welche in der Methode useResources
    //aufgerufen werden auch tatsächlich mit den richtigen Parametern aufgerufen werden
    verify(waterTank).useWaterTank(10);
    verify(beanContainer).useBeans(5);
  }

  @Test
  void givenEnoughResources_whenCanMakeCoffee_thenReturnTrue() {
    when(waterTank.hasEnoughWater(10)).thenReturn(true);
    when(beanContainer.hasEnoughBeans(10)).thenReturn(true);

    //Überprüfung auf erwarteten Boolean-Wert:
    assertTrue(coffeeMachine.canMakeCoffee(10, 10));
  }

  @Test
  void givenEnoughResources_whenMakeCoffee_thenReturnSuccess() {
    when(waterTank.hasEnoughWater(10)).thenReturn(true);
    when(beanContainer.hasEnoughBeans(10)).thenReturn(true);

    //Hier rufen wir die Methode auf und schreiben den return Wert in eine Variable
    String result = coffeeMachine.makeCoffee(10, 10);

    //Hier überprüfen wir, ob der return Wert mit dem übereinstimmt, was herauskommen sollte
    assertEquals("Kaffee wird gekocht", result);

    verify(waterTank).useWaterTank(10);
    verify(beanContainer).useBeans(10);
  }

  //Es fehlen noch ein paar Tests, damit du selber probieren kannst welche zu schreiben :)
}