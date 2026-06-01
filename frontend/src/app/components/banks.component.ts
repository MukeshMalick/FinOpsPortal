import { Component, OnInit } from '@angular/core';
import { BankService } from '../services/bank.service';
import { downloadCsv } from '../utils/csv.util';

@Component({
  selector: 'app-banks',
  template: `
  <app-navbar>
    <h3>Banks</h3>
    <button mat-raised-button (click)="refresh()">Refresh</button>
    <button mat-button color="primary" (click)="export()">Export CSV</button>
    <mat-list>
      <mat-list-item *ngFor="let b of banks">{{b.name}}</mat-list-item>
    </mat-list>
  </app-navbar>`
})
export class BanksComponent implements OnInit {
  banks: any[] = [];
  constructor(private svc: BankService) {}
  ngOnInit(): void { this.refresh(); }
  refresh() { this.svc.list().subscribe((res: any) => this.banks = res); }
  export() { downloadCsv('banks.csv', this.banks); }
}
