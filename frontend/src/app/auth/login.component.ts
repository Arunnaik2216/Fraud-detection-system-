import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../services/auth.service';
@Component({ selector:'app-login', standalone:true, imports:[FormsModule],
  template:`<h2>Login</h2>
  <form (ngSubmit)="submit()">
    <input [(ngModel)]="email" name="email" type="email" placeholder="Email" required>
    <input [(ngModel)]="password" name="password" type="password" placeholder="Password" required>
    <button type="submit">Login</button>
    <p *ngIf="error">{{error}}</p>
  </form>` })
export class LoginComponent {
  email=''; password=''; error='';
  constructor(private auth:AuthService, private router:Router){}
  submit(){ this.auth.login({email:this.email,password:this.password}).subscribe({
    next:()=>this.router.navigate(['/dashboard']),
    error:()=>this.error='Invalid email or password' }); }
}
