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
}
