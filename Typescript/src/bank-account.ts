import { Horloge } from "./horloge"

export class BankAccount {
  #solde: number
  #mouvements: Array<Mouvement>
  #horloge: Horloge

  constructor(solde: number, horloge?: Horloge) {
    this.#solde = solde
    this.#mouvements = []
    this.#horloge =
      horloge ??
      new (class implements Horloge {
        maintenant(): Date {
          return new Date()
        }
      })()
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
      date: this.#horloge.maintenant().toISOString(),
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
