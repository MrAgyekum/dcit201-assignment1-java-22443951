# DCIT 201 Assignment 1: OOP Principles in Java

Name: Agyekum Ohene Daniel 

Student ID: 22443951  
Repository: https://github.com/MrAgyekum/dcit201-assignment1-java-22443951

## Question 1: Encapsulation

### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```
### Output
```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Kofi withdraws more than balance: false
Ama breaks daily limit with 4500: false
Change PIN with wrong old PIN: false
Change PIN to 12ab: false
Change PIN to 4321: true
Old PIN after change: false
New PIN after change: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama's transactions: 4
Kofi's transactions: 1
Ama Mensah (024****567): GHS 7190.00
Kofi Boateng (020****543): GHS 300.00
```
### In your README
There is no `setBalance()` because the balance should only change through `deposit`, `withdraw` and `transfer`, which check the rules. A setter would let any code skip those checks. There is no `getPin()` because no other class needs to read the PIN; the wallet compares it itself.

If `balance` were public, any code could set it to any value, even a negative one, without a PIN, without the daily limit and without counting a transaction.

## Question 2: Inheritance

### How to run
```
cd q2-inheritance
javac *.java
java VehicleTest
```
### Output
```
Reg: GR-1000-24 | Capacity: 5
Fare for 20 km: GHS 35.00
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 45.60
Reg: AS-2222-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GT-9999-25 | Capacity: 40 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```
### In your README
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Compiler error from overriding `getRegistrationNumber()` in `Taxi`:

```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The method is declared `final` in `Vehicle`, so no subclass may replace it. This guarantees every vehicle reports its registration number the same way.

## Question 3: Polymorphism

### How to run
```
cd q3-polymorphism
javac *.java
java PayrollTest
```
### Output
```
E001 | Akua Owusu | Salaried | GHS 4000.00
E002 | Yaw Darko | Hourly | GHS 3500.00
E003 | Efua Arthur | Commission | GHS 2500.00
E004 | Kojo Asante | Intern | GHS 1200.00m
Total payroll: GHS 11200.00
Default bonus for Akua Owusu: GHS 400.00
15% bonus for Akua Owusu: GHS 600.00
Akua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Arthur sold GHS 20000.00
Kojo Asante is on a fixed amount
```
### In your README
**Compile-time polymorphism:** the two overloaded `calculateBonus` methods in `Payroll`. The compiler chooses one from the arguments.

**Run-time polymorphism:** `calculatePay()` and `getRole()` are overridden in the subclasses. `toString()`, `totalPayroll` and `calculateBonus` call them, and Java chooses the version while the program runs.

Each employee prints the correct role although the array is `Employee[]` because the array type only limits which methods can be called. Which version runs depends on the actual object (dynamic binding).

## Question 4: Abstraction

### How to run
```
cd q4-abstraction
javac *.java
java NotificationTest
```
### Output
```
SMS to 0241234567: Lectures start Monday. (GHS 0.05)
SMS to 0209876543: Exam notice. Exam notice. Exam... (GHS 0.10)
Email to ama@st.ug.edu.gh: Your results are now available... (GHS 0.00)
Push to tok_abc12345: Library closes at 9pm today. (GHS 0.00)
FAILED: invalid Email recipient: kofi.example.com
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
```
### In your README
Compiler error from `new Notification("a", "b")`:

```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

`Notification` is abstract: it has methods with no body, so Java will not create an object of it.

`Notification` is an abstract class because all notifications share fields, a constructor, getters and the `send()` method. `Schedulable` is an interface because it only describes an ability that some notifications have (SMS and email) and others do not (push).

