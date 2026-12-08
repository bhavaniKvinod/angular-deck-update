export type Role = 'ADMIN' | 'EMPLOYER' | 'JOBSEEKER';

export interface UserDTO {
  userId?: number;
  firstName: string;
  lastName: string;
  email: string;
  password: string;
  address: string;
  role: Role;
}

export interface EmployerDTO extends UserDTO {
  type: 'employer';
  companyName: string;
  industry: string;
  location: string;
}

export interface JobSeekerDTO extends UserDTO {
  type: 'jobSeeker';
  resumeUrl: string;
  skills: string;
  expYears: number;
}

export type RegisterRequest = EmployerDTO | JobSeekerDTO;
