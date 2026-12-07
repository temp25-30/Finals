import java.util.Scanner;

public class WEEK16_F_ACTIVITY2_OOP{ 
  private static final Scanner scanner = new Scanner(System.in);
  //program 1-------------------------------------------------------------------------------------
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
    System.out.println("\nProgram 1: Animal Demo\n" +
                       dog.getName() + ": " + dog.makeSound() + "\n" +
                       cat.getName() + ": " + cat.makeSound() + "\n");
  }
  //program 2-------------------------------------------------------------------------------------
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
          return Math.PI * this.radius * this.radius; //pi*r^2
      }
    }

    Rectangle rectangle = new Rectangle("Rectangle", 5.0, 4.0);
    Circle circle = new Circle("Circle", 3.0);
    System.out.println("\nProgram 2");
    System.out.printf("%s (%.2f × %.2f): %.2f%n", rectangle.getName(), rectangle.getLength(), rectangle.getWidth(), rectangle.calculateArea());
    System.out.printf("%s (radius %.2f): %.2f%n", circle.getName(),circle.getRadius(), circle.calculateArea());
    System.out.println();
  }
  //program 3-------------------------------------------------------------------------------------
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
  //program 4-------------------------------------------------------------------------------------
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
 //program 5-------------------------------------------------------------------------------------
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
  //program 6-------------------------------------------------------------------------------------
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
  //program 7-------------------------------------------------------------------------------------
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


// Program 8-------------------------------------------------------------------------------------
public static void libraryDemo() {
    abstract class LibraryItem {
        protected String itemId;
        protected String title;
        protected int daysOverdue;

        public LibraryItem(String itemId, String title, int daysOverdue) {
            this.itemId = itemId;
            this.title = title;
            setDaysOverdue(daysOverdue);
        }

        public void setDaysOverdue(int daysOverdue) {
            if (daysOverdue < 0) {
                throw new IllegalArgumentException("Days overdue cannot be negative.");
            }
            this.daysOverdue = daysOverdue;
        }

        public int getDaysOverdue() {
            return daysOverdue;
        }

        public abstract double calculateLateFee();
    }

    class Book extends LibraryItem {
        public Book(String itemId, String title, int daysOverdue) {
            super(itemId, title, daysOverdue);
        }
        @Override
        public double calculateLateFee() {
            return daysOverdue * 5.0;
        }
    }

    class Magazine extends LibraryItem {
        public Magazine(String itemId, String title, int daysOverdue) {
            super(itemId, title, daysOverdue);
        }

        @Override
        public double calculateLateFee() {
            return Math.min(daysOverdue * 3.0, 30.0);
        }
    }

    class DVD extends LibraryItem {
        public DVD(String itemId, String title, int daysOverdue) {
            super(itemId, title, daysOverdue);
        }

        @Override
        public double calculateLateFee() {
            return daysOverdue * 10.0;
        }
    }

    // Store items
    java.util.ArrayList<LibraryItem> items = new java.util.ArrayList<>(); //dynamic array

    items.add (new Book("B001", "Java Programming", 4));
    items.add(new Magazine("M001", "Tech Monthly", 12));
    items.add(new DVD("D001", "Inception", 0));

    double totalFees = 0.0;
    int overdueCount = 0;

    for (int i = 0; i < items.size(); i++) {
        LibraryItem item = items.get(i);
        double fee = item.calculateLateFee();
        totalFees += fee;

        if (fee > 0) {
            overdueCount++;
        }

        String type = item.getClass().getSimpleName();
        System.out.printf("%s (%d days): PHP %.2f", type, item.getDaysOverdue(), fee);

        if (i < items.size() - 1) {
            System.out.print(" | ");
        }
    }
    System.out.printf("%nTotal: PHP %.2f across %d items%n", totalFees, overdueCount);
}
//program 9-------------------------------------------------------------------------------------
public static void checkoutDemo() {
    abstract class Product {
        protected String name;
        protected double unitPrice;
        protected int quantity;

        public Product(String name, double unitPrice, int quantity) {
            if (unitPrice < 0) {
                throw new IllegalArgumentException("Unit price cannot be negative.");
            }
            if (quantity < 1) {
                throw new IllegalArgumentException("Quantity must be at least 1.");
            } 
            this.name = name;
            this.unitPrice = unitPrice;
            this.quantity = quantity;
        }

        public double getBaseSubtotal() {
            return unitPrice * quantity;
        }

        public abstract double calculateSubtotal();
    }

    class RegularProduct extends Product {
        public RegularProduct(String name, double unitPrice, int quantity) {
            super(name, unitPrice, quantity);
        }

        @Override
        public double calculateSubtotal() {
            return getBaseSubtotal();
        }
    }

    class DiscountedProduct extends Product {
        private double discountPercent;

        public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercent) {
            super(name, unitPrice, quantity);
            if (discountPercent < 0 || discountPercent > 100) {
                throw new IllegalArgumentException("Discount percent must be between 0 and 100.");
            }
            this.discountPercent = discountPercent;
        }

        @Override
        public double calculateSubtotal() {
            return getBaseSubtotal() * (1 - discountPercent / 100.0);
        }

        public double getDiscountPercent() {
            return discountPercent;
        }
    }

    class BundleProduct extends Product {
        public BundleProduct(String name, double unitPrice, int quantity) {
            super(name, unitPrice, quantity);
        }

        @Override
        public double calculateSubtotal() {
            int chargeableUnits = (quantity / 3) * 2 + (quantity % 3);
            return chargeableUnits * unitPrice;
        }
    }

    java.util.ArrayList<Product> cart = new java.util.ArrayList<>();
    cart.add(new RegularProduct("Regular", 100.0, 2));
    cart.add(new DiscountedProduct("Discounted", 200.0, 3, 10.0));
    cart.add(new BundleProduct("Bundle", 50.0, 7));

    double grandTotal = 0.0;

    for (int i = 0; i < cart.size(); i++) {
        Product item = cart.get(i);
        double subtotal = item.calculateSubtotal();
        grandTotal += subtotal;

        if (item instanceof DiscountedProduct) {
            DiscountedProduct dp = (DiscountedProduct) item;
            System.out.printf("%s (%d x PHP %.0f, %.0f%% off): PHP %.2f",
                    item.name, item.quantity, item.unitPrice, dp.getDiscountPercent(), subtotal);
        } else {
            System.out.printf("%s (%d x PHP %.0f): PHP %.2f",
                    item.name, item.quantity, item.unitPrice, subtotal);
        }

        if (i == 0) {
            System.out.print(" | ");
        } else if (i == 1) {
            System.out.println();
        } else {
            System.out.print(" | ");
        }
    }

    System.out.printf("Grand total: PHP %.2f%n", grandTotal);
}

//program 10-------------------------------------------------------------------------------------
public static void utilityBillingDemo() {
    abstract class UtilityAccount {
        protected String accountNumber;
        protected String accountHolder;

        public UtilityAccount(String accountNumber, String accountHolder) {
            this.accountNumber = accountNumber;
            this.accountHolder = accountHolder;
        }

        public abstract double calculateBill();
        public abstract String getSummaryLabel();
    }

    class ElectricityAccount extends UtilityAccount {
        private double kwhUsed;

        public ElectricityAccount(String accountNumber, String accountHolder, double kwhUsed) {
            super(accountNumber, accountHolder);
            if (kwhUsed < 0) {
                throw new IllegalArgumentException("Electricity usage cannot be negative.");
            }
            this.kwhUsed = kwhUsed;
        }

        @Override
        public double calculateBill() {
            if (kwhUsed <= 100) {
                return kwhUsed * 10.0;
            }
            return (100 * 10.0) + ((kwhUsed - 100) * 15.0);
        }

        @Override
        public String getSummaryLabel() {
            return String.format("Electricity (%.0f kWh)", kwhUsed);
        }
    }

    class WaterAccount extends UtilityAccount {
        private double cubicMetersUsed;

        public WaterAccount(String accountNumber, String accountHolder, double cubicMetersUsed) {
            super(accountNumber, accountHolder);
            if (cubicMetersUsed < 0) {
                throw new IllegalArgumentException("Water usage cannot be negative.");
            }
            this.cubicMetersUsed = cubicMetersUsed;
        }

        @Override
        public double calculateBill() {
            if (cubicMetersUsed <= 10) {
                return cubicMetersUsed * 20.0;
            }
            return (10 * 20.0) + ((cubicMetersUsed - 10) * 35.0);
        }

        @Override
        public String getSummaryLabel() {
            return String.format("Water (%.0f m\u00B3)", cubicMetersUsed);
        }
    }

    class InternetAccount extends UtilityAccount {
        private double gbUsed;

        public InternetAccount(String accountNumber, String accountHolder, double gbUsed) {
            super(accountNumber, accountHolder);
            if (gbUsed < 0) {
                throw new IllegalArgumentException("Internet usage cannot be negative.");
            }
            this.gbUsed = gbUsed;
        }

        @Override
        public double calculateBill() {
            if (gbUsed <= 100) {
                return 999.0;
            }
            return 999.0 + ((gbUsed - 100) * 10.0);
        }

        @Override
        public String getSummaryLabel() {
            return String.format("Internet (%.0f GB)", gbUsed);
        }
    }

    UtilityAccount[] accounts = {
        new ElectricityAccount("A-101", "Main Building", 120),
        new WaterAccount("B-202", "Science Lab", 15),
        new InternetAccount("C-303", "Library Hall", 120)
    };

    UtilityAccount highestAccount = accounts[0];
    double highestBill = accounts[0].calculateBill();

    for (int i = 0; i < accounts.length; i++) {
        UtilityAccount acc = accounts[i];
        double bill = acc.calculateBill();

        if (bill > highestBill) {
            highestBill = bill;
            highestAccount = acc;
        }

        System.out.printf("%s: PHP %,.2f", acc.getSummaryLabel(), bill);

        if (i == 0) {
            System.out.print(" | ");
        } else if (i == 1) {
            System.out.println();
        } else {
            System.out.print(" | ");
        }
    }

    String highestName = highestAccount.getClass().getSimpleName().replace("Account", "");
    System.out.printf("Highest bill: %s, PHP %,.2f%n", highestName, highestBill);
}

//main driver-------------------------------------------------------------------------------------
public static void main(String[] args) {
    while (true) {
      System.out.println("\t\tMAIN MENU\n" +
                        "1. Program 1: Animal Demo\t6. Program 6: Rental Demo\n" +
                        "2. Program 2: Shape Demo\t7. Program 7: Bank Demon\n" +
                        "3. Program 3: Employee Demo\t8. Program 8: Library Demo\n" +
                        "4. Program 4: Delivery Demo\t9. Program 9: Checkout Demo\n" +
                        "5. Program 5: Student Demo\t10. Program 10: Utility Billing Demo\n" + 
                        "0. Exit Program." +
                        "\nSelect a program to run (1-10): ");

      String choice = scanner.nextLine();

      while(true){
        switch (choice) {
          case "0":
            System.out.println("Terminating program...");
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
          case "8":
            libraryDemo();
            break;
          case "9":
            checkoutDemo();
            break;
          case "10":
            utilityBillingDemo();
            break;
          default:
            System.out.println("Invalid choice! Please select between 0 and 10.");
            break;
        }
        break;
      }
    }
  }
}
