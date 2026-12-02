package ocac.tdd1;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FizzBuzz {
  private final int limite;

  public FizzBuzz(int limite) {
    this.limite = limite;
  }

  public List<String> liste() {
    List<String> liste = new ArrayList<>();
    for (int i = 1; i <= limite; i++) {
      String remplacement = "";
      if (i % 3 == 0) {
        remplacement = "Fizz";
      }
      if (i % 5 == 0) {
        remplacement += "Buzz";
      }
      if (i % 7 == 0) {
        remplacement += "Bazz";
      }
      if (remplacement.isEmpty()) {
        remplacement = String.valueOf(i);
      }
      liste.add(remplacement);
    }
    return liste;
  }

  public List<String> liste2() {
    return IntStream.rangeClosed(1, limite)
        .boxed()
        .map(FizzBuzz::transform)
        .collect(Collectors.toList());
  }

  private static String transform(int i) {
    String remplacement = "";
    if (i % 3 == 0) {
      remplacement = "Fizz";
    }
    if (i % 5 == 0) {
      remplacement += "Buzz";
    }
    if (i % 7 == 0) {
      remplacement += "Bazz";
    }
    if (remplacement.isEmpty()) {
      remplacement = String.valueOf(i);
    }
    return remplacement;
  }
}
