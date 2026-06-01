import { Component, OnInit } from '@angular/core';
import { IncidentService } from '../services/incident.service';

@Component({
  selector: 'app-dashboard',
  template: `
  <div>
    <h1>Dashboard</h1>
    <mat-card *ngIf="incidents">
      <mat-card-title>Recent incidents</mat-card-title>
      <mat-list>
        <mat-list-item *ngFor="let i of incidents">{{i.title}} — {{i.severity}}</mat-list-item>
      </mat-list>
    </mat-card>
  </div>`
})
export class DashboardComponent implements OnInit {
  incidents: any[] = [];
  constructor(private incidentService: IncidentService) {}
  ngOnInit(): void { this.incidentService.list().subscribe((res: any) => this.incidents = res); }
}
