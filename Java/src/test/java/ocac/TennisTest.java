package ocac;

import ocac.tdd1.Game;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TennisTest {

  @Test
  @DisplayName("le match commence, le score est love-ALL")
  void testLoveAll() {
    // GIVEN
    var game = new Game();
    // THEN
    var expected = "love-ALL";
    Assertions.assertEquals(expected, game.score2());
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
  @DisplayName("Les 2 joueurs marquent un point: le score est de 15-ALL")
  void testQuinzeALL() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();

    // WHEN
    game.joueur2marque();

    // THEN
    var expected = "15-ALL";
    Assertions.assertEquals(expected, game.score2());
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

  @Test
  @DisplayName("Le joueur 1 marque 3 point et le joueur 2 marque 1 point : le score est de 40-15")
  void test14() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();

    // WHEN
    game.joueur2marque();

    // THEN
    var expected = "40-15";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("Le joueur 1 marque 4 point et le joueur 2 marque 1 point : le joueur 1 gagne")
  void test15() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();

    // WHEN
    game.joueur2marque();

    // THEN
    var expected = "1 WINS 40-15";
    Assertions.assertEquals(expected, game.score());
  }

  // Le joueur 1 marque 1 point et le joueur 2 marque 4 : 2 WINS 15-40
  @Test
  @DisplayName("Le joueur 1 marque 1 point et le joueur 2 marque 4 points: 2 WINS 15-40")
  void test16() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();
    game.joueur2marque();
    game.joueur2marque();
    game.joueur2marque();

    // WHEN
    game.joueur2marque();

    // THEN
    var expected = "2 WINS 15-40";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("Les 2 joueurs marquent quatre points: le score est de DEUCE")
  void test17() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur2marque();
    game.joueur2marque();
    game.joueur2marque();

    // WHEN
    game.joueur2marque();

    // THEN
    var expected = "DEUCE";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("Les 2 joueurs marquent 5 points: le score est de DEUCE")
  void test18() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur2marque();
    game.joueur2marque();
    game.joueur2marque();
    game.joueur2marque();

    // WHEN
    game.joueur2marque();

    // THEN
    var expected = "DEUCE";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("Le score est de 40-40, joueur 1 marque: le score est 1 ADV")
  void test19() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();

    game.joueur2marque();
    game.joueur2marque();
    game.joueur2marque();

    // WHEN
    game.joueur1marque();

    // THEN
    var expected = "1 ADV";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("Le score est de DEUCE, joueur 1 marque: le score est 1 ADV")
  void test20() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();

    game.joueur2marque();
    game.joueur2marque();
    game.joueur2marque();
    game.joueur2marque();

    // WHEN
    game.joueur1marque();

    // THEN
    var expected = "1 ADV";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("Le score est de 40-40, joueur 2 marque: le score est 2 ADV")
  void test21() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();

    game.joueur2marque();
    game.joueur2marque();
    game.joueur2marque();

    // WHEN
    game.joueur2marque();

    // THEN
    var expected = "2 ADV";
    Assertions.assertEquals(expected, game.score());
  }

  @Test
  @DisplayName("Le score est de DEUCE, joueur 2 marque: le score est 2 ADV")
  void test22() {
    // GIVEN
    var game = new Game();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();
    game.joueur1marque();

    game.joueur2marque();
    game.joueur2marque();
    game.joueur2marque();
    game.joueur2marque();

    // WHEN
    game.joueur2marque();

    // THEN
    var expected = "2 ADV";
    Assertions.assertEquals(expected, game.score());
  }
}
