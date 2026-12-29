export interface StudentRecord {
  rollNumber: string;
  name: string;
  department: string;
  courseCode: string;
  marks: number;
}

export class EnrolledStudent implements StudentRecord {
  constructor(
    public rollNumber: string,
    public name: string,
    public department: string,
    public courseCode: string,
    public marks: number
  ) {}

  summary(): string {
    return `[${this.rollNumber}] ${this.name} (${this.department}) -> ${this.courseCode}: ${this.marks}/100`;
  }
}

const sample = new EnrolledStudent("2300030884", "Macharla Lokesh Babu", "CSE", "CS301", 88);
console.log(sample.summary());