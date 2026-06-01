import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { downloadCsv } from '../utils/csv.util';

@Component({
  selector: 'app-users',
  template: `
  <app-navbar>
    <h3>Users</h3>
    <button mat-raised-button (click)="refresh()">Refresh</button>
    <button mat-button color="primary" (click)="sync()">Sync LDAP</button>
    <button mat-button (click)="export()">Export CSV</button>
    <mat-list>
      <mat-list-item *ngFor="let u of users">{{u.username}} — Roles: {{u.roles?.length}}</mat-list-item>
    </mat-list>
  </app-navbar>`
})
export class UsersComponent implements OnInit {
  users: any[] = [];
  constructor(private http: HttpClient) {}
  ngOnInit(): void { this.refresh(); }
  refresh() { this.http.get('/api/admin/users').subscribe((res: any) => this.users = res); }
  sync() { this.http.post('/api/admin/sync-ldap', {}).subscribe(() => this.refresh()); }
  export() { downloadCsv('users.csv', this.users); }
}
