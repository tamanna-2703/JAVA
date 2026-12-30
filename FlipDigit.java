public class FlipDigit {
  public static void main(String[] args) {
    int num = 31245;
    int position = 0;
    int sum=0;

    while (num > 0) {
      int lastDigit = num % 10; // Get the last digit
      position++;
      int pow=(int)Math.pow(10, lastDigit-1);
      sum+=position*pow;
      num /= 10; // Remove the last digit from the number
    }

    System.out.println("The flipped number is: " + sum );
  }
  
}
