import { Component, OnInit } from '@angular/core';
import { SlaService } from '../services/sla.service';

@Component({
  selector: 'app-sla',
  template: `
  <app-navbar>
    <h2>SLA Reports</h2>
    <mat-list>
      <mat-list-item *ngFor="let s of records">{{s.serviceName}} — {{s.month}} — Breach: {{s.breach}}</mat-list-item>
    </mat-list>

    <div style="display:flex; align-items:center; gap:8px; margin-top:12px;">
      <button mat-button (click)="prev()" [disabled]="page<=0">Previous</button>
      <span>Page {{page+1}} of {{totalPages}}</span>
      <button mat-button (click)="next()" [disabled]="page+1>=totalPages">Next</button>
      <span style="margin-left:16px;">Size:
        <select (change)="changeSize($event.target.value)" [value]="size">
          <option [value]="5">5</option>
          <option [value]="10">10</option>
          <option [value]="25">25</option>
        </select>
      </span>
    </div>
  </app-navbar>`
})
export class SlaListComponent implements OnInit {
  records: any[] = [];
  page = 0;
  size = 10;
  total = 0;
  totalPages = 1;
  constructor(private svc: SlaService) {}

  ngOnInit(): void { this.loadPage(); }

  loadPage() {
    this.svc.list({ page: this.page, size: this.size }).subscribe((res: any) => {
      this.records = res.content || res;
      this.total = res.totalElements ?? (Array.isArray(res) ? res.length : 0);
      this.totalPages = Math.max(1, Math.ceil(this.total / this.size));
    });
  }

  prev() { if (this.page>0) { this.page--; this.loadPage(); } }
  next() { if (this.page+1 < this.totalPages) { this.page++; this.loadPage(); } }
  changeSize(v: any) { this.size = +v; this.page = 0; this.loadPage(); }
}
