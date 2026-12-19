export interface TransactionRequest { userId:string; amount:number; currency:string;
  merchantCategory:string; location:string; homeLocation:string; deviceId:string;
  knownDevice:boolean; transactionsLastHour:number; }
export interface FraudDecision { riskScore:number; decision:'ALLOW'|'REVIEW'|'BLOCK'; reasons:string[]; }
