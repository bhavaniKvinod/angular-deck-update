import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { UserService } from '../../services/user.service';
import { RegisterRequest } from '../../models/user.model';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './register.component.html',
})
export class RegisterComponent {
  accountType = signal<'employer' | 'jobSeeker'>('jobSeeker');

  firstName = '';
  lastName = '';
  email = '';
  password = '';
  address = '';

  companyName = '';
  industry = '';
  location = '';

  resumeUrl = '';
  skills = '';
  expYears: number | null = null;

  errorMessage = signal<string | null>(null);

  constructor(
    private userService: UserService,
    private router: Router,
  ) {}

  setAccountType(type: 'employer' | 'jobSeeker'): void {
    this.accountType.set(type);
  }

  onSubmit(): void {
    this.errorMessage.set(null);

    const base = {
      firstName: this.firstName,
      lastName: this.lastName,
      email: this.email,
      password: this.password,
      address: this.address,
    };

    const request: RegisterRequest =
      this.accountType() === 'employer'
        ? {
            ...base,
            type: 'employer',
            role: 'EMPLOYER',
            companyName: this.companyName,
            industry: this.industry,
            location: this.location,
          }
        : {
            ...base,
            type: 'jobSeeker',
            role: 'JOBSEEKER',
            resumeUrl: this.resumeUrl,
            skills: this.skills,
            expYears: this.expYears ?? 0,
          };

    this.userService.register(request).subscribe({
      next: () => this.router.navigateByUrl('/login'),
      error: () => this.errorMessage.set('Registration failed. Please check your details.'),
    });
  }
}
