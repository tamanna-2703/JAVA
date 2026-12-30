public class reverseNum {
  public static void main(String args[]){
    int num = 1897;
    int rev=0;
    while(num>0){
      int lastDigit =num%10;
      rev=rev*10+lastDigit;
      num/=10;
    }
    System.out.println("Reversed number: " + rev);
  }  
}
