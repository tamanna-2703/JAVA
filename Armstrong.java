public class Armstrong {
  public static void main(String[] args) {
    int num = 153;
    int originalNum = num;
    int sum = 0;

    while (num > 0) {
      int lastDigit = num % 10; // Get the last digit
      sum += (int)Math.pow(lastDigit, 3); // Add the cube of the digit to the sum
      num /= 10; // Remove the last digit from the number
    }

    if (sum == originalNum) {
      System.out.println(originalNum + " is an Armstrong number.");
    } else {
      System.out.println(originalNum + " is not an Armstrong number.");
    }
  }  
}
