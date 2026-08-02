public class CodingExercise2_JavaOperators {
  public static void main(String[] args){
    int a = 20;
    int b = 10;
    int sum = a + b;
    int difference = a - b;
    int product = a * b;
    int quotient = a / b;
    boolean isGreater = a > b;
    boolean logicalResult = a > b && b > 0;
    System.out.println("Addition: " + sum);
    System.out.println("Subtraction: " + difference);
    System.out.println("Multiplication: " + product);
    System.out.println("Division: " + quotient);
    System.out.println("Is a greater than b? " + isGreater);
    System.out.println("Is a > b and b > 0? " + logicalResult);
  }
}