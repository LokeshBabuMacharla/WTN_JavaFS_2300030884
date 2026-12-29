import { Component } from "@angular/core";
import { FormBuilder, ReactiveFormsModule, Validators } from "@angular/forms";
import { CommonModule } from "@angular/common";

@Component({
  selector: "app-student-search",
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  template: `
    <h2>Angular Student Search</h2>
    <form [formGroup]="form" (ngSubmit)="submit()">
      <input formControlName="rollNumber" placeholder="Roll Number" />
      <input formControlName="department" placeholder="Department" />
      <button type="submit" [disabled]="form.invalid">Search</button>
    </form>
  `
})
export class StudentSearchComponent {
  form = this.fb.group({
    rollNumber: ["2300030884", Validators.required],
    department: ["CSE", Validators.required]
  });

  constructor(private fb: FormBuilder) {}

  submit() {}
}