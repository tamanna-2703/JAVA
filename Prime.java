public class Prime {
  public static void main(String[] args) {
    // int num =90;
    // int count =0;
    // for(int i=1;i<=num;i++){
    //   if(num%i==0){
    //     count++;
    //   }
    // } 
    // System.out.println(count==2?num+" is a prime number":num+" is not a prime number");

    //bettter
    //  int num =90;
    // for(int i=2;i<num;i++){
    //   if(num%i==0){
    //     System.out.println(num+" is not a prime number");
    //     return;
    //   }
    // } 
    // System.out.println(num+" is a prime number");

    //optimal approach
    int num =908;
    for(int i=2;i<Math.sqrt(num);i++){
      if(num%i==0){
        System.out.println(num+" is not a prime number");
        return;
      }
    } 
    System.out.println(num+" is a prime number");
  }
}
