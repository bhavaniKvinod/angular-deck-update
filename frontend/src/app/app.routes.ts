import { Routes } from '@angular/router';
import { JobListComponent } from './pages/job-list/job-list.component';
import { LoginComponent } from './pages/login/login.component';
import { RegisterComponent } from './pages/register/register.component';
import { JobFormComponent } from './pages/job-form/job-form.component';
import { employerGuard } from './guards/employer.guard';

export const routes: Routes = [
  { path: '', redirectTo: 'jobs', pathMatch: 'full' },
  { path: 'jobs', component: JobListComponent },
  { path: 'jobs/new', component: JobFormComponent, canActivate: [employerGuard] },
  { path: 'jobs/:id/edit', component: JobFormComponent, canActivate: [employerGuard] },
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  { path: '**', redirectTo: 'jobs' },
];
