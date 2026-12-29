import { Component } from "@angular/core";
import { FormBuilder, ReactiveFormsModule, Validators } from "@angular/forms";
import { CommonModule } from "@angular/common";

@Component({
  selector: "app-bus-search",
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  template: `
    <h2>Angular Bus Search</h2>
    <form [formGroup]="form" (ngSubmit)="submit()">
      <input formControlName="from" placeholder="From City" />
      <input formControlName="to" placeholder="To City" />
      <button type="submit" [disabled]="form.invalid">Search</button>
    </form>
    @if (submitted) {
      <p>Searching buses from {{ form.value.from }} to {{ form.value.to }}...</p>
    }
  `
})
export class BusSearchComponent {
  submitted = false;
  form = this.fb.group({
    from: ["Vijayawada", Validators.required],
    to: ["Hyderabad", Validators.required]
  });
  constructor(private fb: FormBuilder) {}
  submit() { this.submitted = true; }
}
