export interface LoginRequest {
  email: string;
  password: string;
}

export interface ApiResponse<T> {
  statusCode: number;
  message: string;
  data: T;
}

export interface JwtPayload {
  sub: string;
  roles: string[];
  iat: number;
  exp: number;
}
