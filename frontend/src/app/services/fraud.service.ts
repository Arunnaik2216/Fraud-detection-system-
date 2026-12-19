import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AlertResponse, DashboardStats, TransactionRequest, TransactionResponse } from '../models/transaction.model';
import { AuthService } from './auth.service';
@Injectable({ providedIn:'root' })
export class FraudService {
  private api='http://localhost:8080/api';
  constructor(private http:HttpClient, private auth:AuthService){}
  private headers(){ return { headers:new HttpHeaders({Authorization:`Bearer ${this.auth.token}`}) }; }
  check(t:TransactionRequest):Observable<TransactionResponse>{
    return this.http.post<TransactionResponse>(`${this.api}/transactions/check`,t,this.headers()); }
  recent():Observable<TransactionResponse[]>{
    return this.http.get<TransactionResponse[]>(`${this.api}/transactions`,this.headers()); }
  stats():Observable<DashboardStats>{
    return this.http.get<DashboardStats>(`${this.api}/transactions/stats`,this.headers()); }
  openAlerts():Observable<AlertResponse[]>{
    return this.http.get<AlertResponse[]>(`${this.api}/alerts`,this.headers()); }
  reviewAlert(id:number,action:'APPROVE'|'BLOCK'):Observable<AlertResponse>{
    return this.http.post<AlertResponse>(`${this.api}/alerts/${id}/review`,{action},this.headers()); }
}
