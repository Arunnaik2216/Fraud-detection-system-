import { Component } from '@angular/core';
import { FraudService } from '../services/fraud.service';
import { FraudDecision } from '../models/transaction.model';
@Component({ selector:'app-transactions', templateUrl:'./transactions.component.html' })
export class TransactionsComponent {
  amount = 500; result?: FraudDecision;
  constructor(private fraud: FraudService) {}
  check() {
    this.fraud.check({ userId:'u1', amount:this.amount, currency:'INR',
      merchantCategory:'groceries', location:'Delhi', homeLocation:'Delhi',
      deviceId:'d1', knownDevice:true, transactionsLastHour:1 })
      .subscribe(r => this.result = r);
  }
}
