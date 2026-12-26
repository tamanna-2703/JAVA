class WrapperTypes{
  public static void main(String[] args) {
    int x=10; //primitive data type
    Float f=10.5f;  
    Character c='a';
    long l=1000000000L;
    Integer y=20; //boxing
    Integer z=20; //autoboxing
    
System.out.println(x);    System.out.println(y==z); //true because both y and z are pointing to the same object in memory
    y=y+10; //unboxing and then boxing again
    System.out.println(y==z); //false because y is now pointing to a new object in memory

System.out.println("Integer value: " + y);
    System.out.println("Float value: " + f);
    System.out.println("Character value: " + c);
    System.out.println("Long value: " + l);

  System.out.println(y.toString()); //converting integer to string
  System.out.println(Integer.parseInt("123")); //converting string to integer

  System.out.println(y.floatValue()); //converting integer to float

  System.out.println(y.longValue()); //converting integer to long

  System.out.println(y.byteValue()); //converting integer to byte
  }
}