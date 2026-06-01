import { Injectable } from '@angular/core';
import { CanActivate, ActivatedRouteSnapshot, Router } from '@angular/router';
import { AuthService } from '../services/auth.service';

@Injectable({ providedIn: 'root' })
export class RoleGuard implements CanActivate {
  constructor(private auth: AuthService, private router: Router) {}
  canActivate(route: ActivatedRouteSnapshot): boolean {
    const expected = route.data['roles'] as string[];
    const roles = this.auth.getRoles();
    if (!expected || expected.some(r => roles.includes(r))) return true;
    this.router.navigate(['/']);
    return false;
  }
}
