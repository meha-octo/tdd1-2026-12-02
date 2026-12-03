package ocac;

import ocac.tdd1.Game;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TennisTest {
  @Test
  @DisplayName("le match commence, le score est love-love")
  void test1() {
    // GIVEN
    var game = new Game();
    // THEN
    var expected = "love-love";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("le joueur 1 a marqué un point, alors le score est 15-love")
  void test2() {
    // GIVEN
    var game = new Game();
    // WHEN
    game.joueur1marque();
    // THEN
    var expected = "15-love";
    Assertions.assertEquals(expected, game.score());
  }
}
