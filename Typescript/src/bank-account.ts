export class BankAccount {
  #solde: number
  #mouvements: Array<Mouvement>

  constructor(solde: number) {
    this.#solde = solde
    this.#mouvements = []
  }

  solde(): number {
    return this.#solde
  }

  deposer(montant: number): void {
    this.#effectuerMouvement(montant)
  }

  retirer(montant: number) {
    this.#effectuerMouvement(-montant)
  }

  mouvements(): ReadonlyArray<Mouvement> {
    return this.#mouvements
  }

  #effectuerMouvement(transaction: number): void {
    this.#solde += transaction
    this.#mouvements.push({
      date: new Date().toISOString().replace(/T.*/, ""),
      transaction,
      balance: this.#solde,
    })
  }
}

type Mouvement = {
  date: string
  transaction: number
  balance: number
}
