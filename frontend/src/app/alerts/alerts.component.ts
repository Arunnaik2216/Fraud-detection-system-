import { Component } from '@angular/core';
@Component({ selector:'app-alerts', template:`
  <h2>Fraud alerts</h2>
  <table><tr><th>User</th><th>Amount</th><th>Risk</th><th>Decision</th></tr>
  <tr *ngFor="let a of alerts"><td>{{a.user}}</td><td>{{a.amount}}</td>
  <td>{{a.risk}}</td><td>{{a.decision}}</td></tr></table>` })
export class AlertsComponent {
  alerts = [ {user:'u42',amount:150000,risk:100,decision:'BLOCK'},
             {user:'u17',amount:60000,risk:40,decision:'REVIEW'} ];
}
