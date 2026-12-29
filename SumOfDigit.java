public class SumOfDigit {
  public static void main(String[] args) {
    int num = 12345;
    int sum = 0;

    while (num > 0) {
      int Lastdigit = num % 10; // Get the last digit
      sum += Lastdigit; // Add the digit to the sum
      num /= 10; // Remove the last digit from the number
    }

    System.out.println("The sum of the digits is: " + sum);
  }
}
