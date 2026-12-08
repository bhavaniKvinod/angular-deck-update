export type JobType = 'REMOTE' | 'WFO' | 'HYBRID';
export type JobStatus = 'ACTIVE' | 'INACTIVE';

export interface Job {
  job_id?: number;
  title: string;
  description: string;
  requirements: string;
  salary_range: string;
  job_type: JobType;
  posted_date: string;
  status: JobStatus;
  employer?: {
    user_id: number;
    first_name: string;
    last_name: string;
    email: string;
    company_name: string;
    industry: string;
    location: string;
  };
}
