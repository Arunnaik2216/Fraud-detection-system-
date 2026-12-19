import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FraudService } from '../services/fraud.service';
import { DashboardStats, TransactionResponse } from '../models/transaction.model';
@Component({ selector:'app-dashboard', standalone:true, imports:[CommonModule],
  templateUrl:'./dashboard.component.html' })
export class DashboardComponent implements OnInit {
  stats:DashboardStats={total:0,allowed:0,review:0,blocked:0,openAlerts:0};
  transactions:TransactionResponse[]=[];
  constructor(private fraud:FraudService){}
  ngOnInit(){
    this.fraud.stats().subscribe(s=>this.stats=s);
    this.fraud.recent().subscribe(t=>this.transactions=t);
  }
  /** Width % for the simple CSS bar chart. */
  bar(value:number){ return this.stats.total? Math.round(value*100/this.stats.total):0; }
}
