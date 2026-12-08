import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { RegisterRequest, UserDTO } from '../models/user.model';

@Injectable({ providedIn: 'root' })
export class UserService {
  private readonly baseUrl = '/api/v1/users';

  constructor(private http: HttpClient) {}

  register(user: RegisterRequest): Observable<UserDTO> {
    return this.http.post<UserDTO>(this.baseUrl, user);
  }
}
