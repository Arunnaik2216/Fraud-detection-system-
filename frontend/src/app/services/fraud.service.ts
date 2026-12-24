import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { AlertResponse, DashboardStats, PagedResponse, TransactionRequest, TransactionResponse } from '../models/transaction.model';
import { AuthService } from './auth.service';
@Injectable({ providedIn:'root' })
export class FraudService {
  private api='http://localhost:8080/api';
  constructor(private http:HttpClient, private auth:AuthService){}
  private headers(){ return { headers:new HttpHeaders({Authorization:`Bearer ${this.auth.token}`}) }; }
  check(t:TransactionRequest):Observable<TransactionResponse>{
    return this.http.post<TransactionResponse>(`${this.api}/transactions/check`,t,this.headers()); }
  // Backend now replies with one page; the dashboard only needs
  // the rows, so unwrap .content here and keep callers unchanged.
  recent(page=0,size=20):Observable<TransactionResponse[]>{
    return this.http.get<PagedResponse<TransactionResponse>>(
      `${this.api}/transactions?page=${page}&size=${size}`,this.headers())
      .pipe(map(r=>r.content)); }
  stats():Observable<DashboardStats>{
    return this.http.get<DashboardStats>(`${this.api}/transactions/stats`,this.headers()); }
  openAlerts(page=0,size=20):Observable<AlertResponse[]>{
    return this.http.get<PagedResponse<AlertResponse>>(
      `${this.api}/alerts?page=${page}&size=${size}`,this.headers())
      .pipe(map(r=>r.content)); }
  reviewAlert(id:number,action:'APPROVE'|'BLOCK'):Observable<AlertResponse>{
    return this.http.post<AlertResponse>(`${this.api}/alerts/${id}/review`,{action},this.headers()); }
}
