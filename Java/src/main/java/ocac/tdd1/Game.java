package ocac.tdd1;

/** Game */
public class Game {
  private int pointsJoueur1 = 0;

  public String score() {
    if (pointsJoueur1 == 1) {
      return "15-love";
    }
    if (pointsJoueur1 == 2) {
      return "30-love";
    }
    return "love-love";
  }

  public void joueur1marque() {
    pointsJoueur1 += 1;
  }
}
