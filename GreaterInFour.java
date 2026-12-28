public class GreaterInFour{
  public static void main(String[] args) {
    int first = 90;
    int second = 20;
    int third = 750;
    int fourth = 100;

    if (first>second){
      if(first>third){
        if(first>fourth){
          System.out.println(first + " is the greatest number");
        } else {
          System.out.println(fourth + " is the greatest number");
        }
      } else {
        if(third>fourth){
          System.out.println(third + " is the greatest number");
        } else {
          System.out.println(fourth + " is the greatest number");
        }
      }
    }else{
      if(second>third){
        if(second>fourth){
          System.out.println(second + " is the greatest number");
        } else {
          System.out.println(fourth + " is the greatest number");
          }
        } else {
          if(third>fourth){
            System.out.println(third + " is the greatest number");
          } else {
            System.out.println(fourth + " is the greatest number");
          }
        }
      }
    }
}