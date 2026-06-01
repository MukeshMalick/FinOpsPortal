import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class BankService {
  private api = '/api/banks';
  constructor(private http: HttpClient) {}
  list(): Observable<any> { return this.http.get(this.api); }
  create(payload: any) { return this.http.post(this.api, payload); }
}
