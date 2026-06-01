import { Component, OnInit } from '@angular/core';
import { ReleaseService } from '../services/release.service';

@Component({
  selector: 'app-releases',
  template: `
  <app-navbar>
    <h2>Releases</h2>
    <mat-list>
      <mat-list-item *ngFor="let r of records">{{r.applicationName}} v{{r.version}} — {{r.status}}</mat-list-item>
    </mat-list>
  </app-navbar>`
})
export class ReleasesListComponent implements OnInit {
  records: any[] = [];
  constructor(private svc: ReleaseService) {}
  ngOnInit(): void { this.svc.list().subscribe((res: any) => this.records = res); }
}
