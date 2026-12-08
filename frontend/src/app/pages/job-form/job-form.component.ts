import { Component, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { JobService } from '../../services/job.service';
import { Job, JobStatus, JobType } from '../../models/job.model';

@Component({
  selector: 'app-job-form',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './job-form.component.html',
})
export class JobFormComponent implements OnInit {
  jobId: number | null = null;

  title = '';
  description = '';
  requirements = '';
  salary_range = '';
  job_type: JobType = 'REMOTE';
  status: JobStatus = 'ACTIVE';
  posted_date = new Date().toISOString().slice(0, 10);

  errorMessage = signal<string | null>(null);

  constructor(
    private jobService: JobService,
    private route: ActivatedRoute,
    private router: Router,
  ) {}

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.jobId = Number(idParam);
      this.jobService.getById(this.jobId).subscribe({
        next: (job) => this.patchForm(job),
        error: () => this.errorMessage.set('Unable to load job.'),
      });
    }
  }

  private patchForm(job: Job): void {
    this.title = job.title;
    this.description = job.description;
    this.requirements = job.requirements;
    this.salary_range = job.salary_range;
    this.job_type = job.job_type;
    this.status = job.status;
    this.posted_date = job.posted_date;
  }

  onSubmit(): void {
    this.errorMessage.set(null);
    const job: Job = {
      title: this.title,
      description: this.description,
      requirements: this.requirements,
      salary_range: this.salary_range,
      job_type: this.job_type,
      status: this.status,
      posted_date: this.posted_date,
    };

    const request = this.jobId
      ? this.jobService.update(this.jobId, job)
      : this.jobService.create(job);

    request.subscribe({
      next: () => this.router.navigateByUrl('/jobs'),
      error: () => this.errorMessage.set('Unable to save job.'),
    });
  }
}
