import { Component, OnInit, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { JobService } from '../../services/job.service';
import { AuthService } from '../../services/auth.service';
import { Job } from '../../models/job.model';

@Component({
  selector: 'app-job-list',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './job-list.component.html',
})
export class JobListComponent implements OnInit {
  jobs = signal<Job[]>([]);
  errorMessage = signal<string | null>(null);

  constructor(
    private jobService: JobService,
    public authService: AuthService,
  ) {}

  ngOnInit(): void {
    this.loadJobs();
  }

  loadJobs(): void {
    this.jobService.getAll().subscribe({
      next: (jobs) => this.jobs.set(jobs),
      error: () => this.errorMessage.set('Unable to load jobs.'),
    });
  }

  deleteJob(id: number): void {
    if (!confirm('Delete this job post?')) return;
    this.jobService.delete(id).subscribe({
      next: () => this.loadJobs(),
      error: () => this.errorMessage.set('Unable to delete job.'),
    });
  }
}
