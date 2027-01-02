import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import {
  AlertResponse,
  DashboardStats,
  PagedResponse,
  TransactionRequest,
  TransactionResponse
} from '../models/transaction.model';
import { AuthService } from './auth.service';

@Injectable({ providedIn: 'root' })
export class FraudService {
  private api = 'http://localhost:8080/api';

  constructor(private http: HttpClient, private auth: AuthService) {}

  private headers() {
    return {
      headers: new HttpHeaders({ Authorization: `Bearer ${this.auth.token}` })
    };
  }

  check(transaction: TransactionRequest): Observable<TransactionResponse> {
    return this.http.post<TransactionResponse>(
      `${this.api}/transactions/check`, transaction, this.headers());
  }

  recent(page = 0, size = 20, decision = ''): Observable<TransactionResponse[]> {
    let url = `${this.api}/transactions?page=${page}&size=${size}`;
    if (decision) {
      url = `${url}&decision=${decision}`;
    }
    return this.http.get<PagedResponse<TransactionResponse>>(url, this.headers())
      .pipe(map(response => response.content));
  }

  stats(): Observable<DashboardStats> {
    return this.http.get<DashboardStats>(
      `${this.api}/transactions/stats`, this.headers());
  }

  openAlerts(page = 0, size = 20, status = 'OPEN'): Observable<AlertResponse[]> {
    return this.http.get<PagedResponse<AlertResponse>>(
      `${this.api}/alerts?page=${page}&size=${size}&status=${status}`, this.headers())
      .pipe(map(response => response.content));
  }

  reviewAlert(id: number, action: 'APPROVE' | 'BLOCK'): Observable<AlertResponse> {
    return this.http.post<AlertResponse>(
      `${this.api}/alerts/${id}/review`, { action }, this.headers());
  }
}
