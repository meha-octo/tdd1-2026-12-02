package ocac.tdd1;

import java.util.Optional;

/** Game */
public class Game {
  private int pointsJoueur1 = 0;
  private int pointsJoueur2 = 0;

  public String score() {
    var scoreJoueur1 = convertPointToScore(this.pointsJoueur1);
    var scoreJoueur2 = convertPointToScore(this.pointsJoueur2);
    return scoreJoueur1
        .flatMap(
            sj1 ->
                this.pointsJoueur1 == this.pointsJoueur2
                    ? Optional.of(sj1 + "-ALL")
                    : scoreJoueur2.map(sj2 -> sj1 + "-" + sj2))
        .or(this::score4PointsEtPlus)
        .orElseGet(
            () ->
                (this.pointsJoueur1 > this.pointsJoueur2)
                    ? "1 WINS 40-" + scoreJoueur2.get()
                    : "2 WINS " + scoreJoueur1.get() + "-40");
  }

  public void joueur1marque() {
    this.pointsJoueur1 += 1;
  }

  public void joueur2marque() {
    this.pointsJoueur2 += 1;
  }

  private Optional<String> score4PointsEtPlus() {
    var diffPointsJoueur2Joueur1 = this.pointsJoueur2 - this.pointsJoueur1;
    var score =
        switch (diffPointsJoueur2Joueur1) {
          case -1 -> "1 ADV";
          case 0 -> "DEUCE";
          case 1 -> "2 ADV";
          default -> null;
        };
    return Optional.ofNullable(score);
  }

  private static Optional<String> convertPointToScore(int point) {
    var scoreJoueur =
        switch (point) {
          case 0 -> "love";
          case 1 -> "15";
          case 2 -> "30";
          case 3 -> "40";
          default -> null;
        };
    return Optional.ofNullable(scoreJoueur);
  }
}
