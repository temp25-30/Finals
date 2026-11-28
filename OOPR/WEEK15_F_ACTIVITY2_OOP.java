import java.util.Scanner;

public class Main { 
  private static final Scanner scanner = new Scanner(System.in);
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

public static void main(String[] args) {
    while (true) {
      System.out.println("\tMAIN MENU");
      System.out.println("1. Program 1: Animal Demo\t6. Program 6: Rental Demo");
      System.out.println("2. Program 2: Shape Demo\t7. Program 7: Bank Demo");
      System.out.println("3. Program 3: Employee Demo");
      System.out.println("4. Program 4: Delivery Demo");
      System.out.println("5. Program 5: Student Demo");
      System.out.print("Select a program to run (1-4): ");

      String choice = scanner.nextLine();
      switch (choice) {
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
          default:
              System.out.println("Invalid choice! Please select between 1 and 4.");
      }
    }
  }
}
