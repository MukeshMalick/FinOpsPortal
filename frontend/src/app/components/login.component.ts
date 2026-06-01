import { Component } from '@angular/core';
import { AuthService } from '../services/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  template: `
  <div style="max-width:360px;margin:auto">
    <h2>Login</h2>
    <form (ngSubmit)="login()">
      <mat-form-field style="width:100%">
        <input matInput placeholder="Username" [(ngModel)]="username" name="username" required />
      </mat-form-field>
      <mat-form-field style="width:100%">
        <input matInput placeholder="Password" [(ngModel)]="password" name="password" type="password" required />
      </mat-form-field>
      <button mat-raised-button color="primary" type="submit">Login</button>
    </form>
  </div>`
})
export class LoginComponent {
  username = '';
  password = '';
  constructor(private auth: AuthService, private router: Router) {}
  login() {
    this.auth.login(this.username, this.password).subscribe((res: any) => {
      this.auth.saveToken(res.token);
      this.router.navigate(['/']);
    });
  }
}
