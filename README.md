# dcit201-assignment1-java--22437517-
Object-Oriented Programming Principles in Java
Nana Yaw Okyere-Asante
22437517
https://github.com/okyereasantenanayaw-tech/dcit201-assignment1-java--22437517-.git
<!-- Questions 1-4: run instructions, outputs and written answers. -->
# Java OOP Assignment

Run each set of commands from the project's top folder. JDK 17 or later is recommended.

The code was compiled and run on Java 21. The `javac` command was not installed, so the same compiler was started with `java -m jdk.compiler/com.sun.tools.javac.Main *.java`. All outputs and compiler errors below are copied from those runs.

## Question 1: Encapsulation

### How to run

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```text
--- Starting state ---
PASS | starting balance -> 0.0
PASS | owner name -> Ama Mensah
PASS | phone number -> 0241234567
PASS | masked phone -> 024****567
PASS | daily limit -> 5000.0
--- Deposits ---
PASS | deposit 8000 -> true
PASS | deposit 0 -> false
PASS | deposit -50 -> false
--- Withdrawals ---
PASS | wrong PIN -> false
PASS | withdraw 0 -> false
PASS | withdraw -10 -> false
PASS | withdraw 1000 -> true
PASS | balance -> 7000.0
--- Transfers ---
PASS | transfer 500 to Kofi -> true
PASS | Kofi's balance -> 500.0
PASS | wrong PIN transfer -> false
PASS | null receiver -> false
PASS | same wallet -> false
--- Balance and daily limit ---
PASS | Kofi withdraws 600 with 500 -> false
PASS | withdraw 3500.01 (over limit) -> false
PASS | withdraw 3500 (reaches limit) -> true
PASS | withdraw 1 after limit -> false
PASS | transfer 1 after limit -> false
PASS | Ama's balance -> 3000.0
PASS | Ama's transaction count -> 4
PASS | Kofi's transaction count -> 1
--- PIN change ---
PASS | wrong old PIN -> false
PASS | 3-digit new PIN -> false
PASS | non-digit new PIN -> false
PASS | valid change -> true
PASS | old PIN no longer works -> false
PASS | new PIN works -> true
--- Invalid construction ---
PASS | phone too short -> Phone number must be 10 digits starting with 0
PASS | phone not starting with 0 -> Phone number must be 10 digits starting with 0
PASS | phone with letters -> Phone number must be 10 digits starting with 0
PASS | null phone -> Phone number must be 10 digits starting with 0
PASS | 3-digit PIN -> PIN must be exactly 4 digits
PASS | non-digit PIN -> PIN must be exactly 4 digits
--- Final wallets ---
Ama Mensah (024****567): GHS 3000.00
Kofi Boateng (020****543): GHS 500.00
```

### Why there is no setBalance() and no getPin()

A `setBalance()` method would let any code set the balance to any value, skipping the PIN check, the amount and funds checks, the daily limit and the transaction count. The balance should change only through `deposit()`, `withdraw()` and `transfer()`, which enforce those rules.

A `getPin()` method would hand the secret to any code holding the wallet, which could then withdraw or transfer money, or change the PIN. The wallet only needs to compare a PIN it is given with the one it stores.

If `balance` were public, any class could write `wallet.balance = 1000000;` or `wallet.balance = -500;`. Money could be created or lost with no validation and no record of a transaction, so the balance could no longer be trusted.

### Choices where the assignment was silent

- `withdrawnToday` is never reset, because no day or date behaviour was asked for.
- A transfer counts as one transaction for the sender and one for the receiver (a deposit).
- `NaN` and infinite amounts are rejected. The owner's name is not validated.
- Money is held in `double` because the method signatures require it. A real payment system would use `BigDecimal` or whole pesewas.

## Question 2: Inheritance

### How to run

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```text
--- One of each type ---
Vehicle: Reg: GR-1234-24 | Capacity: 15
  Fare for 20 km: GHS 35.00
Trotro: Reg: GT-2345-23 | Capacity: 15 | Route: Madina - Circle
  Fare for 20 km: GHS 19.00
Taxi: Reg: GW-3456-22 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 48.00
IntercityBus: Reg: AS-4567-24 | Capacity: 50 | Company: STC
  Fare for 20 km: GHS 70.00
VipBus: Reg: GE-5678-25 | Capacity: 45 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare for 20 km: GHS 105.00
--- The other yes/no cases ---
Taxi: Reg: GW-7890-21 | Capacity: 4 | A/C: No
  Fare for 20 km: GHS 40.00
VipBus: Reg: GE-8901-22 | Capacity: 45 | Company: VIP Jeoun | Wi-Fi: No
  Fare for 20 km: GHS 105.00
--- Getters ---
Taxi registration: GW-3456-22
Taxi capacity: 4
Bus company: STC
Rate per km: 1.5
```

### Class hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Trying to override a final method

This was added inside `Taxi` in a temporary copy of the folder:

```java
@Override
public String getRegistrationNumber() { return "X"; }
```

Compiler error:

```text
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, so no subclass may override it. This guarantees that every kind of vehicle reports the registration number it was constructed with.

### Choices where the assignment was silent

- The test array includes a plain `Vehicle` as well as the four subclasses.
- A/C is shown as part of `getDetails()` using Yes/No, and so is Wi-Fi.

## Question 3: Polymorphism

### How to run

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```text
--- Staff ---
S001 | Akosua Owusu | Salaried | GHS 4000.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Asante | Commission | GHS 3500.00
I004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 12200.00
--- Bonuses for Akosua Owusu (S001) ---
Default 10%: GHS 400.00
Custom 15%: GHS 600.00
--- Descriptions ---
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 30000.00
Kwame Addo is on a fixed amount
--- Overtime boundary at GHS 20 per hour ---
150 hours: GHS 3000.00
160 hours: GHS 3200.00
161 hours: GHS 3230.00
```

### Compile-time and run-time polymorphism

Compile-time polymorphism is method overloading. `Payroll.calculateBonus(Employee e)` and `Payroll.calculateBonus(Employee e, double percent)` share a name, and the compiler picks one from the arguments.

Run-time polymorphism is method overriding. `HourlyEmployee` and `CommissionEmployee` override `calculatePay()` and `getRole()`, and `Intern` overrides `getRole()`. The calls in `toString()` and `totalPayroll()` run the version that belongs to the actual object.

The `instanceof` checks in `describe()` also depend on the run-time type, but they are explicit type tests rather than overriding.

### Why each employee prints the correct role

`Employee[]` sets the type of the references, which controls which methods may be called. Each element still refers to an object of its own class. Java chooses an overridden instance method from the object's class at run time (dynamic dispatch), so `getRole()` inside `toString()` returns "Hourly", "Commission" or "Intern" as appropriate.

### A case that should fail: private fields

The assignment has no invalid-input rule for this question, so the failing case shows that the fields are private. In a temporary copy, `super.calculatePay()` in `CommissionEmployee` was replaced with `monthlySalary`:

```text
CommissionEmployee.java:17: error: monthlySalary has private access in Employee
        return monthlySalary + salesTotal * commissionRate;
               ^
1 error
```

The field is private to `Employee`, so a subclass has to go through `super.calculatePay()`.

### Choices where the assignment was silent

- A commission rate is a fraction (0.05 means 5%). A bonus percentage is a whole number (15 means 15%).
- Negative pay values are not validated.

## Question 4: Abstraction

### How to run

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```text
--- sendAll ---
SMS to 0241234567: Your class starts at 8am. | Cost: GHS 0.05
Email to ama@example.com: Your assignment has been recei... | Cost: GHS 0.00
Push to tok_abc12345: New grade posted | Cost: GHS 0.00
FAILED: invalid SMS recipient: 12345
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: GHS 0.10
Total cost: GHS 0.15
--- scheduleAll ---
SMS to 0241234567 scheduled for 2027-01-15 09:00
Email to ama@example.com scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
--- Validation ---
PASS | phone not starting with 0 -> false
PASS | phone with letters -> false
PASS | email without @ -> false
PASS | email with . only before @ -> false
PASS | token of 11 characters -> false
PASS | token of 12 characters -> true
PASS | token with wrong prefix -> false
PASS | push is Schedulable -> false
--- SMS cost and preview boundaries ---
160 characters: GHS 0.05
161 characters: GHS 0.10
320 characters: GHS 0.10
321 characters: GHS 0.15
SMS to 0241234567: CCCCCCCCCCCCCCCCCCCCCCCCCCCCCC | Cost: GHS 0.05
SMS to 0241234567: CCCCCCCCCCCCCCCCCCCCCCCCCCCCCC... | Cost: GHS 0.05
--- Getters ---
tok_abc12345 / x
```

### Trying new Notification(...)

This line was added to `main` in a temporary copy:

```java
Notification n = new Notification("0241234567", "Hello");
```

Compiler error:

```text
NotificationTest.java:9: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` is abstract. It has no implementation for `getChannel()`, `isValidRecipient()` or `getCost()`, so Java does not allow an object of it to be created. Only a concrete subclass can be instantiated.

### Why an abstract class and an interface

`Notification` is an abstract class because every notification shares state (recipient and message), a constructor, getters and one `send()` algorithm that must not be overridden. Subclasses supply only the parts that differ. An interface cannot hold per-object fields or a constructor, and cannot declare a `final` method.

`Schedulable` is an interface because it describes an optional ability. SMS and email have it and push does not. A class can extend only one class but implement several interfaces, and unrelated classes could also be made schedulable.

### Choices where the assignment was silent

- Email validation applies only the stated rule, so it is deliberately loose.
- An invalid recipient may be constructed and is reported when sent. A `null` message is refused.
- `scheduleAll()` accepts the date and time as plain text without checking it.



I used an AI assistant to break the assignment into phases and steps — read the Word document and turned each question into a checklist and create a roadmap on what to do step by step but all code is written by me.
