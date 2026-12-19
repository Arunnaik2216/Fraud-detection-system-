import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';
import { LoginRequest, LoginResponse, RegisterRequest } from '../models/auth.model';
@Injectable({ providedIn:'root' })
export class AuthService {
  private api='http://localhost:8080/api/auth';
  constructor(private http:HttpClient){}
  register(r:RegisterRequest):Observable<LoginResponse>{
    return this.http.post<LoginResponse>(`${this.api}/register`,r).pipe(tap(res=>this.save(res))); }
  login(r:LoginRequest):Observable<LoginResponse>{
    return this.http.post<LoginResponse>(`${this.api}/login`,r).pipe(tap(res=>this.save(res))); }
  logout(){ localStorage.removeItem('token'); localStorage.removeItem('user'); }
  get token(){ return localStorage.getItem('token'); }
  get isLoggedIn(){ return !!this.token; }
  private save(res:LoginResponse){
    localStorage.setItem('token',res.token);
    localStorage.setItem('user',JSON.stringify(res.user)); }
}
