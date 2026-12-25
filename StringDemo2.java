class StringDemo2{
  public static void main(String args[]){
    //java 1.5 keh above we use string builder to achieve the same functionality as string buffer but it is not thread safe..........string builder is synchronized and string buffer is not synchronized
    // StringBuilder sb = new StringBuilder("Hello");
    //we can also create stringbuilder synchronized by using the below code
    // synchronized(sb){
  //      sb.append(" guys");
  // }
    
    // sb.append(" World");
    // System.out.println(sb);

    StringBuffer sb = new StringBuffer();
    System.out.println("Initial capacity: " + sb.capacity());
    System.out.println("Initial length: " + sb.length());
    sb.append("helloooo");
    System.out.println("Capacity after appending: " + sb.capacity());
    System.out.println("Length after appending: " + sb.length());

    sb.append(" world, how are you doing today?");
    System.out.println("Capacity after appending: " + sb.capacity()); 
//new capacity = (old capacity * 2) + 2, still it is not enough to hold the new string so it will increase the capacity again to the actual length of the string
    System.out.println("Length after appending: " + sb.length());

    //still we append then again it will increase the capacity to the actual length of the string--with the same formula we used above
    sb.append(" I am doing good, thank you for asking!");
    System.out.println("Capacity after appending: " + sb.capacity());
    System.out.println("Length after appending: " + sb.length());
  }
}