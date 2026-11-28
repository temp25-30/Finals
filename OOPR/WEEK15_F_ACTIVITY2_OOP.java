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
    }
    class Rectangle extends Shape{

    }
    class Circle extends Shape{

    }
  }

  public static void main(String[] args) {
    while (true) {
      System.out.println("\tMAIN MENU");
      System.out.println("1. Program 1: Animal Demo");
      System.out.println("2. Program 2");
      System.out.println("3. Program 3");
      System.out.println("4. Exit");
      System.out.print("Select a program to run (1-4): ");

      String choice = scanner.nextLine();
      switch (choice) {
          case "1":
              animalDemo();
              break;
          case "2":
              shapeDemo();
              break;
          case "4":
              System.out.println("Exiting Main Menu. Goodbye!");
              return;
          default:
              System.out.println("Invalid choice! Please select between 1 and 4.");
      }
    }
  }
}