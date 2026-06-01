import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class IncidentService {
  private api = '/api/incidents';
  constructor(private http: HttpClient) {}

  list(filters?: any): Observable<any> {
    let params = new HttpParams();
    if (filters) {
      if (filters.page != null) params = params.set('page', String(filters.page));
      if (filters.size != null) params = params.set('size', String(filters.size));
      ['severity','status','bankId'].forEach(k => { if (filters[k] != null) params = params.set(k, filters[k]); });
    }
    return this.http.get(this.api, { params });
  }

  create(payload: any) {
    return this.http.post(this.api, payload);
  }
  get(id: any) { return this.http.get(`${this.api}/${id}`); }
  update(id: any, payload: any) { return this.http.put(`${this.api}/${id}`, payload); }
}
