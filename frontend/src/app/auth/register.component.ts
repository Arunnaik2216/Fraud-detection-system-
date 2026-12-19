import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../services/auth.service';
@Component({ selector:'app-register', standalone:true, imports:[FormsModule],
  template:`<h2>Create account</h2>
  <form (ngSubmit)="submit()">
    <input [(ngModel)]="fullName" name="fullName" placeholder="Full name" required>
    <input [(ngModel)]="email" name="email" type="email" placeholder="Email" required>
    <input [(ngModel)]="password" name="password" type="password" placeholder="Password (8+ chars)" required>
    <input [(ngModel)]="homeLocation" name="homeLocation" placeholder="Home city">
    <button type="submit">Register</button>
    <p *ngIf="error">{{error}}</p>
  </form>` })
export class RegisterComponent {
  fullName=''; email=''; password=''; homeLocation=''; error='';
  constructor(private auth:AuthService, private router:Router){}
  submit(){ this.auth.register({fullName:this.fullName,email:this.email,
    password:this.password,homeLocation:this.homeLocation}).subscribe({
    next:()=>this.router.navigate(['/dashboard']),
    error:()=>this.error='Could not register. Email may already exist.' }); }
}
