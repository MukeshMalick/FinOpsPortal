import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  template: `
    <mat-toolbar color="primary">FinOps Portal</mat-toolbar>
    <div style="padding:16px">
      <router-outlet></router-outlet>
    </div>
  `
})
export class AppComponent {}
