export {};

class Book {

  title: string;
  author: string;

  constructor(title: string, author: string) {
    this.title = title;

    this.author = author;

  }

  getInfo(): string {
    return this.title + " by "+this.author;
  }
}



const book = new Book("TypeScript Basics", "Asha");

console.log(book.getInfo());





/* */


class LibraryMember {
  readonly memberId: string;
  private borrowedCount = 0;


  constructor(memberId: string) {
    this.memberId = memberId;
  }


  borrow(): void {

    if (this.borrowedCount > 2) {
      console.log("Limit reached: you can borrow only 3 books");
      return;

    }

    this.borrowedCount++;

  }


  getBorrowedCount(): number {

    return this.borrowedCount;

  }
}

const member = new LibraryMember("M-101");

member.borrow();
member.borrow();
member.borrow();
member.borrow();

console.log("2. " + member.memberId + " has borrowed " + member.getBorrowedCount());


//member.memberId = "M-102";
// classes-lab.ts:73:8 - error TS2540: Cannot assign to 'memberId' because it is a read-only property.

//console.log(member.borrowedCount);
// classes-lab.ts:76:20 - error TS2341: Property 'borrowedCount' is private and only accessible within class 'LibraryMember'.

class Laptop {
  constructor(public brand: string, private price: number) {}

  priceAfterDiscount(percent: number): number {

    return this.price - (this.price*percent)/100;

  }
}



const laptop = new Laptop("Dell", 50000);
console.log(laptop.priceAfterDiscount(10));


/*   */

class Result {
  private _score = 0;



  set score(value: number) {

    if (value < 0 || value > 100) {
      console.log("Invalid score: " + value);
      return;
    }

    this._score = value;

  }

  get grade(): string {
    if (this._score >= 90) return "A";


    if (this._score >= 75) return "B";

    if (this._score >= 50) return "C";

    return "F";
  }
}



const result = new Result();
result.score = 120;
result.score = 82;
console.log("4. Grade: " + result.grade);




class IdGenerator {
  static nextId = 1;

  static generate(): string {
    return "EMP - " + IdGenerator.nextId++;
  }
}

console.log(IdGenerator.generate() + ", " + IdGenerator.generate() + ", " + IdGenerator.generate());




class Employee {


  constructor(public name: string, public salary: number) {}

  describe(): string {

    return this.name + " earns " + this.salary;

  }
}

class Manager extends Employee {

  constructor(name: string, salary: number, public teamSize: number) {
    super(name, salary);
  }


  override describe(): string {

    return super.describe() + " and manages " + this.teamSize + " people";

  }
}

console.log(new Employee("Ravi", 40000).describe());

console.log(new Manager("Meera", 90000, 5).describe());



abstract class Vehicle {
  constructor(public name: string) {}

  abstract wheels(): number;

  info(): string {

    return this.name + " has " + this.wheels() + " wheels";


  }
}

class Car extends Vehicle {
  wheels(): number {

    return 4;
  }
}

class Bike extends Vehicle {
  wheels(): number {
    return 2;
  }
}



const vehicles: Vehicle[] = [
    new Car("Car 1"), new Bike("Bike 1")];
vehicles.forEach((v) => console.log(v.info()));

//new Vehicle("Test");
// classes-lab.ts:211:1 - error TS2511: Cannot create an instance of an abstract class.


interface Payable {

  pay(amount: number): string;

}

class UpiPayment implements Payable {


  constructor(private upiId: string) {}

  pay(amount: number): string {

    return "Paid " + amount + " using UPI (" + this.upiId + ")";
  }

}

class CardPayment implements Payable {
  constructor(private lastFour: string) {}

  pay(amount: number): string {

    return "Paid " + amount + " using card ending " + this.lastFour;
  }
}

const payments: Payable[] = [new UpiPayment("asha@okbank"), new CardPayment("4321")];
payments.forEach((p) => console.log(p.pay(500)));

//An abstract class is like an implementation but incomplete
//An interface is like a contract and doesn't contain any "real" code
