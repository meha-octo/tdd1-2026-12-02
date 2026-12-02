package ocac.tdd1;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {
  private final int limite;

  public FizzBuzz(int limite) {
    this.limite = limite;
  }

  public List<String> listeFizzBuzz() {
    List<String> liste = new ArrayList<>();
    for (int i = 1; i <= limite; i++) {
      String remplacement = "";
      if (i % 3 == 0) {
        remplacement = "Fizz";
      }
      if (i % 5 == 0) {
        remplacement += "Buzz";
      }
      if (remplacement.isEmpty()) {
        remplacement = String.valueOf(i);
      }
      liste.add(remplacement);
    }
    return liste;
  }

  public List<String> listeFizzBuzzBazz() {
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
}
