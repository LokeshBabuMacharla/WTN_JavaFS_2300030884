export interface Ticket {
  pnr: string;
  passenger: string;
  from: string;
  to: string;
  fare: number;
}

export class BusTicket implements Ticket {
  constructor(
    public pnr: string,
    public passenger: string,
    public from: string,
    public to: string,
    public fare: number
  ) {}

  summary(): string {
    return `[${this.pnr}] ${this.passenger}: ${this.from} -> ${this.to} (INR ${this.fare})`;
  }
}

const sample = new BusTicket("RP482910", "Lokesh Babu", "Vijayawada", "Hyderabad", 799);
console.log(sample.summary());
