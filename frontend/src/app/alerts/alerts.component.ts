import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FraudService } from '../services/fraud.service';
import { AlertResponse } from '../models/transaction.model';
@Component({ selector:'app-alerts', standalone:true, imports:[CommonModule],
  template:`<h2>Open Fraud Alerts</h2>
  <div *ngFor="let a of alerts">
    <p>#{{a.id}} {{a.userEmail}} - risk {{a.riskScore}} - {{a.explanation}}</p>
    <button (click)="review(a.id,'APPROVE')">Approve</button>
    <button (click)="review(a.id,'BLOCK')">Block</button>
  </div>` })
export class AlertsComponent implements OnInit {
  alerts:AlertResponse[]=[];
  constructor(private fraud:FraudService){}
  ngOnInit(){ this.load(); }
  load(){ this.fraud.openAlerts().subscribe(a=>this.alerts=a); }
  review(id:number,action:'APPROVE'|'BLOCK'){
    this.fraud.reviewAlert(id,action).subscribe(()=>this.load()); }
}
