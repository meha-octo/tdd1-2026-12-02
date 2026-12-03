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

  @Test
  @DisplayName("le score est de 15-love, le joueur 1 a marqué 1 point, alors le score est 30-love")
  void test3() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();

    // WHEN
    game.joueur1marque();

    // THEN
    var expected = "30-love";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("le score est de 30-love, le joueur 1 a marqué 1 point, alors le score est 40-love")
  void test4() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();
    game.joueur1marque();

    // WHEN
    game.joueur1marque();

    // THEN
    var expected = "40-love";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("le score est de 40-love, le joueur 1 a marqué 1 point, alors le joueur 1 a gagné")
  void test5() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();

    // WHEN
    game.joueur1marque();

    // THEN
    var expected = "1 WINS 40-love";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("le joueur 1 a gagné, il ne peut plus marquer")
  void test6() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();

    // WHEN
    game.joueur1marque();

    // THEN
    var expected = "1 WINS 40-love";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("le joueur 2 a marqué un point, alors le score est love-15")
  void test7() {
    // GIVEN
    var game = new Game();
    // WHEN
    game.joueur2marque();
    // THEN
    var expected = "love-15";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("le score est de love-15, le joueur 2 a marqué 1 point, alors le score est love-30")
  void test8() {
    // GIVEN
    var game = new Game();
    game.joueur2marque();

    // WHEN
    game.joueur2marque();

    // THEN
    var expected = "love-30";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("le score est de love-30, le joueur 2 a marqué 1 point, alors le score est love-40")
  void test9() {
    // GIVEN
    var game = new Game();
    game.joueur2marque();
    game.joueur2marque();

    // WHEN
    game.joueur2marque();

    // THEN
    var expected = "love-40";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("le score est de love-40, le joueur 2 a marqué 1 point, alors le joueur 2 a gagné")
  void test10() {
    // GIVEN
    var game = new Game();
    game.joueur2marque();
    game.joueur2marque();
    game.joueur2marque();

    // WHEN
    game.joueur2marque();

    // THEN
    var expected = "2 WINS love-40";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("le joueur 2 a gagné, il ne peut plus marquer")
  void test11() {
    // GIVEN
    var game = new Game();
    game.joueur2marque();
    game.joueur2marque();
    game.joueur2marque();
    game.joueur2marque();

    // WHEN
    game.joueur2marque();

    // THEN
    var expected = "2 WINS love-40";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("Les 2 joueurs marquent un point: le score est de 15-15")
  void test12() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();

    // WHEN
    game.joueur2marque();

    // THEN
    var expected = "15-15";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("Le joueur 1 marque 2 point et le joueur 2 marque 1 point : le score est de 30-15")
  void test13() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();
    game.joueur1marque();

    // WHEN
    game.joueur2marque();

    // THEN
    var expected = "30-15";
    Assertions.assertEquals(expected, game.score());
  }

  // Le match commence : love-love DONE
  // Le joueur 1 marque 1 point : 15-love DONE
  // Le joueur 1 marque 2 points: 30-love DONE
  // Le joueur 1 marque 3 points: 40-love DONE
  // Le joueur 1 marque 4 points: 1 WINS 40-love DONE
  // Le joueur 1 marque 5 points: 1 WINS 40-love DONE
  // Le joueur 2 marque 1 point : love-15 DONE
  // Le joueur 2 marque 2 points: love-30 DONE
  // Le joueur 2 marque 3 points: love-40 DONE
  // Le joueur 2 marque 4 points: 2 WINS love-40 DONE
  // Le joueur 2 marque 5 points: 2 WINS love-40 DONE

  // Les 2 joueurs marquent un point: le score est de 15-15 DONE
  // Le joueur 1 marque 2 point et le joueur 2 marque 1 : 30-15
  // Le joueur 1 marque 3 point et le joueur 2 marque 1 : 40-15
  // Le joueur 1 marque 4 point et le joueur 2 marque 1 : 1 WINS 40-15
  // Le joueur 1 marque 1 point et le joueur 2 marque 2 : 15-30
  // Le joueur 1 marque 1 point et le joueur 2 marque 3 : 15-40
  // Le joueur 1 marque 1 point et le joueur 2 marque 4 : 2 WINS 15-40

  // Les 2 joueurs marquent deux points: le score est de 30-30
  // Les 2 joueurs marquent trois points: le score est de 40-40
  // Les 2 joueurs marquent quatre points: le score est de deuce
  // Le joueur 1 marque 2 point et le joueur 2 marque 3 : 30-40
  // Le joueur 1 marque 2 point et le joueur 2 marque 4 : 2 WINS 30-40
  // Le joueur 1 marque 4 point et le joueur 2 marque 2 : 1 WINS 40-30
  // Le joueur 1 marque 3 point et le joueur 2 marque 2 : 40-30

}
