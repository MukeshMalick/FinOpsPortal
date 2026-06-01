import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ReleaseService {
  private api = '/api/releases';
  constructor(private http: HttpClient) {}

  list(filters?: any): Observable<any> {
    let params = new HttpParams();
    if (filters) Object.keys(filters).forEach(k => filters[k] && (params = params.set(k, filters[k])));
    return this.http.get(this.api, { params });
  }

  create(payload: any) { return this.http.post(this.api, payload); }
}
