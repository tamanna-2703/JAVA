import java.math.BigInteger;
import java.math.BigDecimal;

public class BigTypes{
  public static void main(String[] args){
    BigInteger b = new BigInteger("123456789012345678901234567890");
    BigInteger b2 = new BigInteger("987654321098765432109876543210");
    BigInteger sum = b.add(b2); //immutable object, so it returns a new BigInteger object with the sum of b and b2
    System.out.println("Sum: " + sum);  
    BigDecimal bd = new BigDecimal("1234567890.12345678901234567890");
    System.out.println("BigDecimal: " + bd);
  }

}