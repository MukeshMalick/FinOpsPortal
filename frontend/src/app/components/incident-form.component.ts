import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { IncidentService } from '../services/incident.service';
import { BankService } from '../services/bank.service';
import { MatSnackBar } from '@angular/material/snack-bar';

@Component({
  selector: 'app-incident-form',
  template: `
  <app-navbar>
    <h2>{{isEdit ? 'Edit' : 'Create'}} Incident</h2>
    <form [formGroup]="form" (ngSubmit)="save()" style="max-width:600px">
      <mat-form-field style="width:100%"><mat-label>Title</mat-label><input matInput formControlName="title"></mat-form-field>
      <mat-form-field style="width:100%"><mat-label>Description</mat-label><textarea matInput formControlName="description"></textarea></mat-form-field>
      <mat-form-field style="width:48%; margin-right:4%"><mat-label>Severity</mat-label>
        <mat-select formControlName="severity"><mat-option value="LOW">LOW</mat-option><mat-option value="MEDIUM">MEDIUM</mat-option><mat-option value="HIGH">HIGH</mat-option></mat-select>
      </mat-form-field>
      <mat-form-field style="width:48%"><mat-label>Status</mat-label>
        <mat-select formControlName="status"><mat-option value="OPEN">OPEN</mat-option><mat-option value="IN_PROGRESS">IN_PROGRESS</mat-option><mat-option value="RESOLVED">RESOLVED</mat-option></mat-select>
      </mat-form-field>
      <mat-form-field style="width:100%"><mat-label>Bank</mat-label>
        <mat-select formControlName="bankId">
          <mat-option *ngFor="let b of banks" [value]="b.id">{{b.name}}</mat-option>
        </mat-select>
      </mat-form-field>
      <div style="margin-top:12px">
        <button mat-raised-button color="primary" type="submit" [disabled]="form.invalid">Save</button>
        <button mat-button type="button" (click)="cancel()">Cancel</button>
      </div>
    </form>
  </app-navbar>`
})
export class IncidentFormComponent implements OnInit {
  form: FormGroup;
  banks: any[] = [];
  isEdit = false;
  id: any = null;

  constructor(private fb: FormBuilder, private svc: IncidentService, private bankSvc: BankService, private route: ActivatedRoute, private router: Router, private snack: MatSnackBar) {
    this.form = this.fb.group({ title: ['', Validators.required], description: [''], severity: ['MEDIUM', Validators.required], status: ['OPEN', Validators.required], bankId: [null] });
  }

  ngOnInit(): void {
    this.bankSvc.list().subscribe((res: any) => this.banks = res || []);
    this.route.paramMap.subscribe(pm => {
      const id = pm.get('id');
      if (id) {
        this.isEdit = true; this.id = id;
        this.svc.get(id).subscribe((res: any) => {
          this.form.patchValue({ title: res.title, description: res.description, severity: res.severity, status: res.status, bankId: res.bank?.id });
        }, err => {
          this.snack.open('Failed to load incident', 'Close', { duration: 4000 });
        });
      }
    });
  }

  save() {
    if (this.form.invalid) return;
    const payload = { ...this.form.value };
    if (this.isEdit) {
      this.svc.update(this.id, payload).subscribe(() => { this.snack.open('Incident updated', 'OK', { duration: 3000 }); this.router.navigate(['/incidents']); }, err => this.snack.open('Failed to update', 'Close', { duration: 4000 }));
    } else {
      this.svc.create(payload).subscribe(() => { this.snack.open('Incident created', 'OK', { duration: 3000 }); this.router.navigate(['/incidents']); }, err => this.snack.open('Failed to create', 'Close', { duration: 4000 }));
    }
  }

  cancel() { this.router.navigate(['/incidents']); }
}
