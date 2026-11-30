import java.util.Scanner;

public class WEEK16_F_ACTIVITY2_OOP{ 
  private static final Scanner scanner = new Scanner(System.in);
  //program 1
  public static void animalDemo(){
    abstract class Animal {
        private String name;

        public Animal(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public abstract String makeSound();
    }

    class Dog extends Animal {
        public Dog(String name) {
            super(name);
        }

        @Override
        public String makeSound() {
            return "Bark";
        }
    }

    class Cat extends Animal {
        public Cat(String name) {
            super(name);
        }

        @Override
        public String makeSound() {
            return "Meow";
        }
    }
    Animal dog = new Dog("Bruno");
    Animal cat = new Cat("Luna");
    System.out.println("\nProgram 1: Animal Demo");
    System.out.println(dog.getName() + ": " + dog.makeSound());
    System.out.println(cat.getName() + ": " + cat.makeSound() + "\n");
  }
  //program 2
  public static void shapeDemo(){
    abstract class Shape {
      private String name;

      public Shape(String name) {
          this.name = name;
      }

      public String getName() {
          return name;
      }

      public abstract double calculateArea();
    }
    class Rectangle extends Shape{
      private Double length;
      private Double width;

      public Rectangle(String name, Double len, Double wid){
        super(name);
        this.length = len;
        this.width = wid;
      }

      public double getLength() {
          return this.length;
      }
      public double getWidth() {
          return this.width;
      }
      @Override
      public double calculateArea() {
          return this.length * this.width;
      }
    }
    class Circle extends Shape{
      private double radius;
      public Circle(String name, double rad){
        super(name);
        this.radius = rad;
      }

      public double getRadius(){
        return this.radius;
      }

      @Override
      public double calculateArea() {
          return Math.PI * this.radius * this.radius;
      }
    }

    Rectangle rectangle = new Rectangle("Rectangle", 5.0, 4.0);
    Circle circle = new Circle("Circle", 3.0);
    System.out.println("\nProgram 2");
    System.out.printf("%s (%.2f × %.2f): %.2f%n", rectangle.getName(), rectangle.getLength(), rectangle.getWidth(), rectangle.calculateArea());
    System.out.printf("%s (radius %.2f): %.2f%n", circle.getName(),circle.getRadius(), circle.calculateArea());
    System.out.println();
  }
  //program 3
  public static void employeeDemo(){
    abstract class Employee {
      private String employeeId;
      private String name;

      public Employee(String employeeId, String name) {
          this.employeeId = employeeId;
          this.name = name;
      }

      public String getEmployeeId() {
          return employeeId;
      }

      public String getName() {
          return name;
      }
      public abstract double calculatePay();
    }

    class SalariedEmployee extends Employee {
      private double fixedPay;
      public SalariedEmployee(String employeeId, String name, double fixedPay) {
          super(employeeId, name);
          this.fixedPay = fixedPay;
      }
      @Override
      public double calculatePay() {
          return fixedPay;
      }
    }
    class HourlyEmployee extends Employee {
      private double hoursWorked;
      private double hourlyRate;

      public HourlyEmployee(String employeeId, String name, double hoursWorked, double hourlyRate) {
          super(employeeId, name);
          this.hoursWorked = hoursWorked;
          this.hourlyRate = hourlyRate;
      }

      public double getHoursWorked() {
          return hoursWorked;
      }

      public double getHourlyRate() {
          return hourlyRate;
      }

      @Override
      public double calculatePay() {
          return hoursWorked * hourlyRate;
      }
    }
    Employee emp1 = new SalariedEmployee("E101", "Ana", 15000.00);
    Employee emp2 = new HourlyEmployee("E102", "Ben", 20, 200);

    Employee[] employees = { emp1, emp2 };

    for(Employee emp : employees) {
        System.out.printf("%s | %s | PHP %,.2f", 
            emp.getEmployeeId(), 
            emp.getName(), 
            emp.calculatePay());
        if (emp instanceof HourlyEmployee) {
            HourlyEmployee hourly = (HourlyEmployee) emp;
            System.out.printf(" (%.0f hours at PHP %,.0f per hour)", 
                hourly.getHoursWorked(), 
                hourly.getHourlyRate()
            );
        }
        System.out.println();
    }
  }
  //program 4
  public static void deliveryDemo() {
    abstract class Delivery {
        private String trackingNumber;

        public Delivery(String trackingNumber) {
            this.trackingNumber = trackingNumber;
        }

        public String getTrackingNumber() {
            return trackingNumber;
        }

        public abstract double calculateFee();
    }

    class StandardDelivery extends Delivery {
        private double baseFee;

        public StandardDelivery(String trackingNumber, double baseFee) {
            super(trackingNumber);
            this.baseFee = baseFee;
        }

        @Override
        public double calculateFee() {
            return baseFee;
        }
    }

    class ExpressDelivery extends Delivery {
        private double baseFee;
        private double expressSurcharge;

        public ExpressDelivery(String trackingNumber, double baseFee, double expressSurcharge) {
            super(trackingNumber);
            this.baseFee = baseFee;
            this.expressSurcharge = expressSurcharge;
        }

        public double getBaseFee() {
            return baseFee;
        }

        public double getExpressSurcharge() {
            return expressSurcharge;
        }

        @Override
        public double calculateFee() {
            return baseFee + expressSurcharge;
        }
    }

    Delivery d1 = new StandardDelivery("D101", 80.00);
    Delivery d2 = new ExpressDelivery("D102", 80.00, 50.00);

    Delivery[] deliveries = { d1, d2 };

    for (Delivery d : deliveries) {
        if (d instanceof StandardDelivery) {
            System.out.printf("%s | Standard | PHP %,.2f%n",
                d.getTrackingNumber(),
                d.calculateFee()
            );
        } else if (d instanceof ExpressDelivery) {
            ExpressDelivery express = (ExpressDelivery) d;
            System.out.printf("%s | Express | PHP %,.2f (PHP %,.0f base fee plus PHP %,.0f surcharge)%n",
                express.getTrackingNumber(),
                express.calculateFee(),
                express.getBaseFee(),
                express.getExpressSurcharge()
            );
        }
    }
}
 //program 5
  public static void studentDemo(){
    abstract class Student {
      protected String studentId;
      protected String name;

      public Student(String studentId, String name) {
          this.studentId = studentId;
          this.name = name;
      }

      public abstract double calculateGrade();

      public abstract void displayResult();
    }

    // Child class 1
    class LectureStudent extends Student {
      private double quizScore;
      private double examScore;

        public LectureStudent(String studentId, String name, double quizScore, double examScore) {
            super(studentId, name);
            this.quizScore = quizScore;
            this.examScore = examScore;
        }

        @Override
        public double calculateGrade() {
            return (quizScore * 0.40) + (examScore * 0.60);
        }

        @Override
        public void displayResult() {
            System.out.printf("%s | %s | %.2f (quiz %.0f, exam %.0f)%n",
                    studentId, name, calculateGrade(), quizScore, examScore);
        }
    }

    // Child class 2
      class LabStudent extends Student {
          private double activityScore;
          private double practicalScore;

          public LabStudent(String studentId, String name, double activityScore, double practicalScore) {
              super(studentId, name);
              this.activityScore = activityScore;
              this.practicalScore = practicalScore;
          }

          @Override
          public double calculateGrade() {
              return (activityScore * 0.50) + (practicalScore * 0.50);
          }

          @Override
          public void displayResult() {
              System.out.printf("%s | %s | %.2f (activity %.0f, practical %.0f)%n",
                      studentId, name, calculateGrade(), activityScore, practicalScore);
          }
      }

    Student s1 = new LectureStudent("S101", "Mia", 80, 90);
    Student s2 = new LabStudent("S102", "Leo", 85, 95);

    s1.displayResult();
    s2.displayResult();
  }
  //program 6
  public static void rentalDemo(){
    abstract class RentalVehicle {
        protected String plateNumber;
        protected int rentalDays;

        public RentalVehicle(String plateNumber, int rentalDays) {
            if (rentalDays < 1) {
                throw new IllegalArgumentException("Rental period must be at least 1 day.");
            }
            this.plateNumber = plateNumber;
            this.rentalDays = rentalDays;
        }

        public abstract double calculateRentalCost();
    }

    class Car extends RentalVehicle {
        private static final double DAILY_RATE = 1500.0;

        public Car(String plateNumber, int rentalDays) {
            super(plateNumber, rentalDays);
        }

        @Override
        public double calculateRentalCost() {
            return rentalDays * DAILY_RATE;
        }
    }

    class Motorcycle extends RentalVehicle {
        private static final double DAILY_RATE = 600.0;
        private static final double DISCOUNT_RATE = 0.10;

        public Motorcycle(String plateNumber, int rentalDays) {
            super(plateNumber, rentalDays);
        }

        @Override
        public double calculateRentalCost() {
            double total = rentalDays * DAILY_RATE;
            if (rentalDays >= 3) {
                total -= total * DISCOUNT_RATE;
            }
            return total;
        }
    }

    class Van extends RentalVehicle {
        private static final double DAILY_RATE = 2000.0;
        private static final double CLEANING_FEE = 500.0;

        public Van(String plateNumber, int rentalDays) {
            super(plateNumber, rentalDays);
        }

        @Override
        public double calculateRentalCost() {
            return (rentalDays * DAILY_RATE) + CLEANING_FEE;
        }
    }    

    RentalVehicle[] vehicles = {
        new Car("ABC-123", 3),
        new Motorcycle("XYZ-789", 3),
        new Van("VAN-456", 3)
    };

    double combinedTotal = 0;

    System.out.print("Three days each: ");
    for (int i = 0; i < vehicles.length; i++) {
        double cost = vehicles[i].calculateRentalCost();
        combinedTotal += cost;

        String type = vehicles[i].getClass().getSimpleName();
        System.out.printf("%s PHP %,.2f", type, cost);

        if (i < vehicles.length - 1) {
            System.out.print(" | ");
        }
    }

    System.out.printf("%nCombined total: PHP %,.2f%n \n", combinedTotal);    
  }
  //program 7
  public static void bankDemo(){
    abstract class BankAccount {
        protected String accountNumber;
        private double balance;

        public BankAccount(String accountNumber, double openingBalance) {
            if (openingBalance < 0) {
                throw new IllegalArgumentException("Opening balance cannot be negative.");
            }
            this.accountNumber = accountNumber;
            this.balance = openingBalance;
        }

        public double getBalance() {
            return balance;
        }

        public void deposit(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Deposit amount must be positive.");
            }
            balance += amount;
        }

        protected boolean debit(double amount) {
            if (amount <= 0 || amount > balance) {
                return false;
            }
            balance -= amount;
            return true;
        }

        public abstract boolean withdraw(double amount);
    }

    // Child class 1
    class SavingsAccount extends BankAccount {
        private static final double MIN_MAINTAINING_BALANCE = 500.0;

        public SavingsAccount(String accountNumber, double openingBalance) {
            super(accountNumber, openingBalance);
        }

        @Override
        public boolean withdraw(double amount) {
            if (amount <= 0 || (getBalance() - amount) < MIN_MAINTAINING_BALANCE) {
                return false;
            }
            return debit(amount);
        }
    }

    // Child class 2
    class CheckingAccount extends BankAccount {
        private static final double TRANSACTION_FEE = 20.0;

        public CheckingAccount(String accountNumber, double openingBalance) {
            super(accountNumber, openingBalance);
        }

        @Override
        public boolean withdraw(double amount) {
            if (amount <= 0) {
                return false;
            }
            double totalDeduction = amount + TRANSACTION_FEE;
            if (totalDeduction > getBalance()) {
                return false;
            }
            return debit(totalDeduction);
        }
    }

    BankAccount[] accounts = {
        new SavingsAccount("SAV-1001", 1000.0),
        new CheckingAccount("CHK-2001", 1000.0)
    };

    for (BankAccount acc : accounts) {
        String label = (acc instanceof SavingsAccount) ? "Savings" : "Checking";

        boolean firstOk = acc.withdraw(400.0);
        double firstBal = acc.getBalance();

        boolean secondOk = acc.withdraw(200.0);
        double secondBal = acc.getBalance();

        System.out.printf("\n%s: PHP %,.2f after the first attempt%s | PHP %,.2f after the second%s%n",
                label,
                firstBal,
                firstOk ? "" : " (rejected)",
                secondBal,
                secondOk ? "" : " (rejected)");

        System.out.println();
    }    
  }
public static void main(String[] args) {
    while (true) {
      System.out.println("\t\tMAIN MENU");
      System.out.println("1. Program 1: Animal Demo\t6. Program 6: Rental Demo");
      System.out.println("2. Program 2: Shape Demo\t7. Program 7: Bank Demo");
      System.out.println("3. Program 3: Employee Demo\t8. Program 8: Library Demo");
      System.out.println("4. Program 4: Delivery Demo\t9. Program 9: Checkout Demo");
      System.out.println("5. Program 5: Student Demo\t10. Program 10: Utility Billing Demo\n0. Exit Program.");
      System.out.print("\nSelect a program to run (1-10): ");

      String choice = scanner.nextLine();
      switch (choice) {
          case "0":
              System.out.println("Exiting Main Menu. Goodbye!");
              return;
          case "1":
              animalDemo();
              break;
          case "2":
              shapeDemo();
              break;
          case "3":
              employeeDemo();
              break;
          case "4":
              deliveryDemo();
              break;
          case "5":
              studentDemo();
              break;
          case "6":
              rentalDemo();
              break;
          case "7":
              bankDemo();
              break;
          default:
              System.out.println("Invalid choice! Please select between 1 and 11.");
      }
    }
  }
}
