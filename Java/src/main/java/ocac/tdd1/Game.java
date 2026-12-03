package ocac.tdd1;

/** Game */
public class Game {
  private int pointsJoueur1 = 0;
  private int pointsJoueur2 = 0;

  public String score() {
    if (pointsJoueur1 == 1) {
      return "15-love";
    }
    if (pointsJoueur1 == 2) {
      return "30-love";
    }
    if (pointsJoueur1 == 3) {
      return "40-love";
    }
    if (pointsJoueur1 >= 4) {
      return "1 WINS 40-love";
    }

    if (pointsJoueur2 == 1){
      return "love-15";
    }
    if (pointsJoueur2 == 2){
      return "love-30";
    }
    if (pointsJoueur2 == 3){
      return "love-40";
    }
    if (pointsJoueur2 >= 4) {
      return "2 WINS love-40";
    }
    return "love-love";
  }

  public void joueur1marque() {
    pointsJoueur1 += 1;
  }

  public void joueur2marque() {
    pointsJoueur2 += 1;
  }
}
