
public class EvenOdd {
  //appraoch 1--using if else-modules-mum%2==0
  public static void main(String[] args) {
    int num = 15;
    if (num % 2 == 0) {
      System.out.println(num + " is even");
    } else {
      System.out.println(num + " is odd");
    }
  
  //using bitwise--XOR, AND, OR
  //XOR
  if ((num ^ 1) == num + 1){
    System.out.println(num + " is even");
  } else {
    System.out.println(num + " is odd");
  }
  //AND
  if ((num & 1) == 0){
    System.out.println(num + " is even");
  } else {
    System.out.println(num + " is odd");
  }
  //OR
  if ((num | 1) == num + 1){
    System.out.println(num + " is even");
  } else {
    System.out.println(num + " is odd");
  }
}
}
