package org.kata.tddintroworkshop.fizzbuzz;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/* Unit test for simple App. */
public class FizzBuzzTest {
  FizzBuzz fizzBuzz;

  @BeforeEach()
  public void setup() {
    fizzBuzz = new FizzBuzz();
  }

  @ParameterizedTest
  @ValueSource(ints = {3, 6, 12})
  public void givenMultiple3_returnFizz(int number) {
    Boolean containsFizz = fizzBuzz.calculate(number).contains("Fizz");

    assertTrue(containsFizz);
  }

  @ParameterizedTest
  @ValueSource(ints = {5, 10, 20})
  public void givenMultiple5_returnBuzz(int number){
    Boolean containsBuzz = fizzBuzz.calculate(number).contains("Buzz");

    assertTrue(containsBuzz);
  }

  @ParameterizedTest
  @ValueSource(ints = {15, 30})
  public void givenMultiple3and5_returnFizzBuzz(int number){
    Boolean containsFizzBuzz = fizzBuzz.calculate(number).contains("FizzBuzz");

    assertTrue(containsFizzBuzz);
  }

  @ParameterizedTest
  @ValueSource(ints = {7, 14, 28})
  public void givenMultiple7_returnJazz(int number) {
    Boolean containsJazz = fizzBuzz.calculate(number).contains("Jazz");

    assertTrue(containsJazz);
  }

  @ParameterizedTest
  @ValueSource(ints = {11, 22, 33})
  public void givenMultiple11_returnMozz(int number) {
    Boolean containsMozz = fizzBuzz.calculate(number).contains("Mozz");

    assertTrue(containsMozz);
  }

  @ParameterizedTest
  @ValueSource(ints = {9, 18, 27})
  public void givenMultiple9_replaceFizzwithPezz(int number) {
    String word = fizzBuzz.calculate(number);
    
    Boolean containsPezz = word.contains("Pezz");
    Boolean doesntContainFizz = !(word.contains("Fizz"));

    assertTrue(containsPezz);
    assertTrue(doesntContainFizz);
  }

  @ParameterizedTest
  @ValueSource(ints = {1, 2, 4, 8, 13})
  public void givenNotMultipleOfAnyNumber_returnNumber(int number) {
    String word = fizzBuzz.calculate(number);

    assertEquals(Integer.toString(number), word);
  }

}