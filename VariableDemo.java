public class VariableDemo{
  public static void main(String[] args){
   int id= 1001;// explicit way
   long timeInMs= 123234345;
   float Salary= 12345.67f;
   float saving_Balance=10000.20f;
    id = id+20;

    var x =37; // implicit way(type inference)
    //x = "Hello"; // error: incompatible types: String cannot be converted to int
  }
};