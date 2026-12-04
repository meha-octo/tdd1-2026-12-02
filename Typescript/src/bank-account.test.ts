import { test, expect, vi } from "vitest"
import { BankAccount } from "./bank-account"
import { Horloge } from "./horloge"

test("Connaître le solde du compte quand il est à 500", () => {
  // GIVEN
  const solde = new BankAccount(500).solde()

  // THEN
  expect(solde).toBe(500)
})

test("Connaître le solde du compte quand il est à 501", () => {
  // GIVEN
  const solde = new BankAccount(501).solde()

  // THEN
  expect(solde).toBe(501)
})

test("Pour un compte existant ayant un solde de 500, quand on fait un dépôt de 135, on a un solde de 635", () => {
  // GIVEN
  const account = new BankAccount(500)

  // WHEN
  account.deposer(135)

  // THEN
  const solde = account.solde()
  expect(solde).toBe(635)
})

test("Pour un compte existant ayant un solde de 500, quand on fait un retrait de 90, on a un solde de 410", () => {
  // GIVEN
  const account = new BankAccount(500)

  // WHEN
  account.retirer(90)

  // THEN
  const solde = account.solde()
  expect(solde).toBe(410)
})

test("Pour un compte existant ayant un solde de 500, quand on dépose 135 puis que l'on retire 90, on récupère la liste des transactions sous forme DATE | TRANSACTION | BALANCE", () => {
  // GIVEN
  const horloge: Horloge = new (class implements Horloge {
    #calls = 0
    maintenant(): Date {
      this.#calls += 1
      return this.#calls === 1
        ? new Date("2026-12-04T00:00:00.000Z")
        : new Date("2026-12-04T01:00:00.000Z")
    }
  })()
  const account = new BankAccount(500, horloge)

  // WHEN
  account.deposer(135)
  account.retirer(90)

  // THEN
  const transactions = account.mouvements()
  expect(transactions).toStrictEqual([
    {
      date: "2026-12-04T00:00:00.000Z",
      transaction: +135,
      balance: 635,
    },
    {
      date: "2026-12-04T01:00:00.000Z",
      transaction: -90,
      balance: 545,
    },
  ])
})

// DONE
// Connaître le solde du compte
// Faire un dépôt
// Faire un retrait
// Faire la liste des transactions sous forme DATE | TRANSACTION | BALANCE

// WONTDO
// Faire un test à découvert
