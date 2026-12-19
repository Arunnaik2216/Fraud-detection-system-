export interface RegisterRequest { email:string; fullName:string; password:string; homeLocation?:string; }
export interface LoginRequest { email:string; password:string; }
export interface UserResponse { id:number; email:string; fullName:string; role:string; homeLocation:string; }
export interface LoginResponse { token:string; tokenType:string; user:UserResponse; }
