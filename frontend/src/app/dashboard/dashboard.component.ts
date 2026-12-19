import { Component } from '@angular/core';
@Component({ selector:'app-dashboard', templateUrl:'./dashboard.component.html' })
export class DashboardComponent {
  stats = { totalToday: 1284, allowed: 1190, review: 71, blocked: 23 };
}
