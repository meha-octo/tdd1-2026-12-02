import { test, expect } from "vitest"
import { BankAccount } from "./bank-account"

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
  const account = new BankAccount(500)

  // WHEN
  account.deposer(135)
  account.retirer(90)

  // THEN
  const transactions = account.mouvements()
  expect(transactions).toStrictEqual([
    {
      date: "2026-12-04",
      transaction: +135,
      balance: 635,
    },
    {
      date: "2026-12-04",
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
