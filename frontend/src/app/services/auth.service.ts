import { Injectable, computed, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';
import { ApiResponse, JwtPayload, LoginRequest } from '../models/auth.model';
import { Role } from '../models/user.model';

const TOKEN_KEY = 'authToken';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly token = signal<string | null>(localStorage.getItem(TOKEN_KEY));

  readonly payload = computed<JwtPayload | null>(() => {
    const value = this.token();
    return value ? this.decodeToken(value) : null;
  });

  readonly email = computed(() => this.payload()?.sub ?? null);

  readonly role = computed<Role | null>(() => {
    const roles = this.payload()?.roles ?? [];
    const raw = roles[0];
    return raw ? (raw.replace('ROLE_', '') as Role) : null;
  });

  readonly isLoggedIn = computed(() => {
    const data = this.payload();
    return !!data && data.exp * 1000 > Date.now();
  });

  constructor(private http: HttpClient) {}

  login(request: LoginRequest): Observable<ApiResponse<string>> {
    return this.http
      .post<ApiResponse<string>>('/api/auth/user/login', request)
      .pipe(tap((res) => this.setToken(res.data)));
  }

  logout(): void {
    localStorage.removeItem(TOKEN_KEY);
    this.token.set(null);
  }

  getToken(): string | null {
    return this.token();
  }

  private setToken(token: string): void {
    localStorage.setItem(TOKEN_KEY, token);
    this.token.set(token);
  }

  private decodeToken(token: string): JwtPayload | null {
    const middle = token.split('.')[1];
    if (!middle) return null;
    const base64 = middle.replace(/-/g, '+').replace(/_/g, '/');
    try {
      return JSON.parse(atob(base64));
    } catch {
      return null;
    }
  }
}
