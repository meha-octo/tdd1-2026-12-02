package ocac.tdd1;

/** Game */
public class Game {
  private int pointsJoueur1 = 0;
  private int pointsJoueur2 = 0;

  public String score() {

    if (this.pointsJoueur2 >= 4) {
      if (this.pointsJoueur2 - this.pointsJoueur1 == 1) {
        return "2 ADV";
      }
    }

    if (this.pointsJoueur1 >= 4) {
      if (this.pointsJoueur1 - this.pointsJoueur2 == 1) {
        return "1 ADV";
      }
      if (this.pointsJoueur2 >= 4) {
        return "DEUCE";
      }
      return "1 WINS 40-" + convertPointToScore(this.pointsJoueur2);
    }

    if (this.pointsJoueur2 >= 4) {
      return "2 WINS " + convertPointToScore(this.pointsJoueur1) + "-40";
    }

    if (this.pointsJoueur1 == this.pointsJoueur2) {

      return convertPointToScore(this.pointsJoueur1) + "-ALL";
    }

    return convertPointToScore(this.pointsJoueur1) + "-" + convertPointToScore(this.pointsJoueur2);
  }

  public void joueur1marque() {
    this.pointsJoueur1 += 1;
  }

  public void joueur2marque() {
    this.pointsJoueur2 += 1;
  }

  private static String convertPointToScore(int point) {

    return switch (point) {
      case 1 -> "15";
      case 2 -> "30";
      case 3 -> "40";
      default -> "love";
    };
  }
}
