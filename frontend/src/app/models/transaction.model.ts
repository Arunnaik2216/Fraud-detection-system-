export interface TransactionRequest { userId:string; amount:number; currency:string;
  merchantCategory:string; location:string; homeLocation:string; deviceId:string;
  knownDevice:boolean; transactionsLastHour:number; }
export interface FraudDecision { riskScore:number; decision:'ALLOW'|'REVIEW'|'BLOCK'; reasons:string[]; }
export interface TransactionResponse { id:number; userEmail:string; amount:number; currency:string;
  merchantCategory:string; location:string; riskScore:number; decision:string;
  reasons:string; explanation:string; createdAt:string; }
export interface DashboardStats { total:number; allowed:number; review:number; blocked:number; openAlerts:number; }
// Shape of a paged list reply from the backend (PagedResponse DTO).
// content is the rows on this page; hasNext tells the UI if a
// Next button should be shown.
export interface PagedResponse<T> { content:T[]; page:number; size:number;
  totalElements:number; totalPages:number; hasNext:boolean; }
export interface AlertResponse { id:number; transactionId:number; userEmail:string; riskScore:number;
  status:string; explanation:string; createdAt:string; }
