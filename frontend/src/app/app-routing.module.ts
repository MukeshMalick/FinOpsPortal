import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LoginComponent } from './components/login.component';
import { DashboardComponent } from './components/dashboard.component';
import { AuthGuard } from './guards/auth.guard';
import { IncidentsListComponent } from './components/incidents-list.component';
import { IncidentFormComponent } from './components/incident-form.component';
import { ReleasesListComponent } from './components/releases-list.component';
import { DrListComponent } from './components/dr-list.component';
import { SlaListComponent } from './components/sla-list.component';
import { RoleGuard } from './guards/role.guard';
import { AdminComponent } from './components/admin.component';
import { BanksComponent } from './components/banks.component';
import { UsersComponent } from './components/users.component';

const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: '', component: DashboardComponent, canActivate: [AuthGuard] },
  { path: 'incidents', component: IncidentsListComponent, canActivate: [AuthGuard] },
  { path: 'incidents/new', component: IncidentFormComponent, canActivate: [AuthGuard, RoleGuard], data: { roles: ['ADMIN','INCIDENT_MANAGER'] } },
  { path: 'incidents/:id/edit', component: IncidentFormComponent, canActivate: [AuthGuard, RoleGuard], data: { roles: ['ADMIN','INCIDENT_MANAGER'] } },
  { path: 'releases', component: ReleasesListComponent, canActivate: [AuthGuard] },
  { path: 'dr', component: DrListComponent, canActivate: [AuthGuard] },
  { path: 'sla', component: SlaListComponent, canActivate: [AuthGuard] },
  { path: 'admin', component: AdminComponent, canActivate: [AuthGuard, RoleGuard], data: { roles: ['ADMIN'] }, children: [
    { path: 'banks', component: BanksComponent },
    { path: 'users', component: UsersComponent },
    { path: '', redirectTo: 'banks', pathMatch: 'full' }
  ] },
  { path: '**', redirectTo: '' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
