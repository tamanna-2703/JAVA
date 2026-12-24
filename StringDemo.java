class StringDemo{
  public static void main(String args[]){
    String name="John";//String literal-1object created-in string pool
    String name2="John";//String literal-point to already existing object in string pool
    String name3=new String("John");//creating string by new keyword- 2 objects created-1 in heap and 1 in string pool
    String name4=new String("John");//creating string by new keyword- 2 objects created-1 in heap and 1 in string pool

    System.out.println(name==name2);//true-both point to same object in string pool
    System.out.println(name==name3);//false- name3 points to object in heap and name points to object in string pool
    System.out.println(name3==name4);//false- name3 and name4 point to different objects in heap-they are comapring addresses of objects
    System.out.println(name3.equals(name4));//true- comparing the content of the strings
  }
}