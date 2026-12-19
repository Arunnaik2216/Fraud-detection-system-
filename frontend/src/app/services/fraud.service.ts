import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { TransactionRequest, FraudDecision } from '../models/transaction.model';
@Injectable({ providedIn: 'root' })
export class FraudService {
  private api = 'http://localhost:8080/api/transactions';
  constructor(private http: HttpClient) {}
  check(t: TransactionRequest): Observable<FraudDecision> {
    return this.http.post<FraudDecision>(`${this.api}/check`, t);
  }
}
