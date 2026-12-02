import java.util.List;
import ocac.tdd1.FizzBuzz;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FizzBuzzTest {

  @Test
  @DisplayName("FizzBuzz pour 5")
  void fb5() {
    // GIVEN
    var fizzBuzz = new FizzBuzz(5);

    // WHEN
    var liste = fizzBuzz.listeFizzBuzz();

    // THEN
    var expected = List.of("1", "2", "Fizz", "4", "Buzz");
    Assertions.assertEquals(expected, liste);
  }

  @Test
  @DisplayName("FizzBuzz pour 6")
  void fb6() {
    // GIVEN
    var fizzBuzz = new FizzBuzz(6);

    // WHEN
    var liste = fizzBuzz.listeFizzBuzz();

    // THEN
    var expected = List.of("1", "2", "Fizz", "4", "Buzz", "Fizz");
    Assertions.assertEquals(expected, liste);
  }

  @Test
  @DisplayName("FizzBuzz pour 15")
  void fb15() {
    // GIVEN
    var fizzBuzz = new FizzBuzz(15);

    // WHEN
    var liste = fizzBuzz.listeFizzBuzz();

    Assertions.assertEquals(
        List.of(
            "1",
            "2",
            "Fizz",
            "4",
            "Buzz",
            "Fizz",
            "7",
            "8",
            "Fizz",
            "Buzz",
            "11",
            "Fizz",
            "13",
            "14",
            "FizzBuzz"),
        liste);
  }

  @Test
  @DisplayName("FizzBuzzBazz pour 105")
  void fbb105() {
    // GIVEN
    var fizzBuzz = new FizzBuzz(105);

    // WHEN
    var liste = fizzBuzz.listeFizzBuzzBazz();

    Assertions.assertEquals(
        List.of(
            "1",
            "2",
            "Fizz",
            "4",
            "Buzz",
            "Fizz",
            "Bazz",
            "8",
            "Fizz",
            "Buzz",
            "11",
            "Fizz",
            "13",
            "Bazz",
            "FizzBuzz",
            "16",
            "17",
            "Fizz",
            "19",
            "Buzz",
            "FizzBazz",
            "22",
            "23",
            "Fizz",
            "Buzz",
            "26",
            "Fizz",
            "Bazz",
            "29",
            "FizzBuzz",
            "31",
            "32",
            "Fizz",
            "34",
            "BuzzBazz",
            "Fizz",
            "37",
            "38",
            "Fizz",
            "Buzz",
            "41",
            "FizzBazz",
            "43",
            "44",
            "FizzBuzz",
            "46",
            "47",
            "Fizz",
            "Bazz",
            "Buzz",
            "Fizz",
            "52",
            "53",
            "Fizz",
            "Buzz",
            "Bazz",
            "Fizz",
            "58",
            "59",
            "FizzBuzz",
            "61",
            "62",
            "FizzBazz",
            "64",
            "Buzz",
            "Fizz",
            "67",
            "68",
            "Fizz",
            "BuzzBazz",
            "71",
            "Fizz",
            "73",
            "74",
            "FizzBuzz",
            "76",
            "Bazz",
            "Fizz",
            "79",
            "Buzz",
            "Fizz",
            "82",
            "83",
            "FizzBazz",
            "Buzz",
            "86",
            "Fizz",
            "88",
            "89",
            "FizzBuzz",
            "Bazz",
            "92",
            "Fizz",
            "94",
            "Buzz",
            "Fizz",
            "97",
            "Bazz",
            "Fizz",
            "Buzz",
            "101",
            "Fizz",
            "103",
            "104",
            "FizzBuzzBazz"),
        liste);
  }
}
