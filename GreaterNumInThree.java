public class GreaterNumInThree {
  public static void main(String[] args) {
    int first = 90;
    int second = 20;
    int third = 75;

    if (first>second){
      if (first>third){
        System.out.println(first + " is the greatest number");
      } else {
        System.out.println(third + " is the greatest number");
      }
    } else {
      if (second>third){
        System.out.println(second + " is the greatest number");
      } else {
        System.out.println(third + " is the greatest number");
      }
    }
  }
}
