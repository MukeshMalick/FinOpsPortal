import { Component, OnInit, ViewChild } from '@angular/core';
import { IncidentService } from '../services/incident.service';
import { MatPaginator } from '@angular/material/paginator';
import { MatTableDataSource } from '@angular/material/table';
import { downloadCsv } from '../utils/csv.util';

@Component({
  selector: 'app-incidents',
  template: `
  <app-navbar>
    <h2>Incidents</h2>
    <div style="display:flex;gap:8px;margin-bottom:8px">
      <button mat-raised-button color="primary" (click)="refresh()">Refresh</button>
      <button mat-button (click)="export()">Export CSV</button>
      <button mat-stroked-button color="accent" routerLink="/incidents/new">New Incident</button>
    </div>
    <table mat-table [dataSource]="dataSource" class="mat-elevation-z8">
      <ng-container matColumnDef="incidentId"><th mat-header-cell *matHeaderCellDef>ID</th><td mat-cell *matCellDef="let e">{{e.incidentId}}</td></ng-container>
      <ng-container matColumnDef="title"><th mat-header-cell *matHeaderCellDef>Title</th><td mat-cell *matCellDef="let e">{{e.title}}</td></ng-container>
      <ng-container matColumnDef="severity"><th mat-header-cell *matHeaderCellDef>Severity</th><td mat-cell *matCellDef="let e">{{e.severity}}</td></ng-container>
      <ng-container matColumnDef="status"><th mat-header-cell *matHeaderCellDef>Status</th><td mat-cell *matCellDef="let e">{{e.status}}</td></ng-container>
      <ng-container matColumnDef="actions"><th mat-header-cell *matHeaderCellDef>Actions</th><td mat-cell *matCellDef="let e"><button mat-button routerLink="/incidents/{{e.id}}/edit">Edit</button></td></ng-container>

      <tr mat-header-row *matHeaderRowDef="displayedColumns"></tr>
      <tr mat-row *matRowDef="let row; columns: displayedColumns;"></tr>
    </table>
    <mat-paginator [pageSizeOptions]="[5,10,20]" showFirstLastButtons (page)="pageChanged($event)" [length]="total"></mat-paginator>
  </app-navbar>`
})
export class IncidentsListComponent implements OnInit {
  dataSource = new MatTableDataSource<any>([]);
  displayedColumns: string[] = ['incidentId', 'title', 'severity', 'status','actions'];
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  total = 0;
  pageSize = 10;
  constructor(private service: IncidentService) {}
  ngOnInit(): void { this.refresh(0, this.pageSize); }
  refresh(page = 0, size = 10) {
    this.service.list({ page, size }).subscribe((res: any) => {
      // expecting Spring Data Page object
      this.dataSource.data = res.content || [];
      this.total = res.totalElements || (res.content ? res.content.length : 0);
      setTimeout(() => this.dataSource.paginator = this.paginator);
    });
  }
  pageChanged(event: any) { this.refresh(event.pageIndex, event.pageSize); }
  export() { downloadCsv('incidents.csv', this.dataSource.data); }
}
