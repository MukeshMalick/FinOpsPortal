import { Component } from '@angular/core';
import { AuthService } from '../services/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-navbar',
  template: `
  <mat-sidenav-container>
    <mat-sidenav mode="side" opened fixedInViewport>
      <mat-nav-list>
        <a mat-list-item routerLink="/">Dashboard</a>
        <a mat-list-item routerLink="/incidents">Incidents</a>
        <a mat-list-item routerLink="/releases">Releases</a>
        <a mat-list-item routerLink="/dr">DR Reports</a>
        <a mat-list-item routerLink="/sla">SLA Reports</a>
        <a mat-list-item *ngIf="isAdmin()" routerLink="/admin">Admin</a>
      </mat-nav-list>
    </mat-sidenav>
    <mat-sidenav-content>
      <mat-toolbar color="primary">
        FinOps Portal
        <span style="flex:1 1 auto"></span>
        <button mat-button (click)="logout()">Logout</button>
      </mat-toolbar>
      <div style="padding:16px"><ng-content></ng-content></div>
    </mat-sidenav-content>
  </mat-sidenav-container>
  `
})
export class NavbarComponent {
  constructor(private auth: AuthService, private router: Router) {}
  isAdmin() { return this.auth.getRoles().includes('ADMIN'); }
  logout() { this.auth.logout(); this.router.navigate(['/login']); }
}
