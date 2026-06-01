import { Component } from '@angular/core';

@Component({
  selector: 'app-admin',
  template: `
  <app-navbar>
    <h2>Admin</h2>
    <p>Use the Banks and Users pages to manage entities and trigger LDAP sync.</p>
    <router-outlet></router-outlet>
  </app-navbar>`
})
export class AdminComponent {}
