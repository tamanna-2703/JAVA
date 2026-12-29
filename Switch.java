public class Switch {
  public static void main(String[] args) {
    int day = 4;
    switch (day) {
      case 1:
        System.out.println("Monday");
        break;
      case 2:
        System.out.println("Tuesday");
        break;
      case 3:
        System.out.println("Wednesday");
        break;
      case 4:
        System.out.println("Thursday");
        break;
      case 5:
        System.out.println("Friday");
        break;
      case 6:
        System.out.println("Saturday");
        break;
      case 7:
        System.out.println("Sunday");
        break;
    }
    //switch statement with string-(java7)
    String day1 = "Monday"; 
    switch (day1) {
      case "Monday":
        System.out.println("Monday");
        break;
      case "Tuesday":
        System.out.println("Tuesday");
        break;
      case "Wednesday":
        System.out.println("Wednesday");
        break;
      case "Thursday":
        System.out.println("Thursday");
        break;
      case "Friday":
        System.out.println("Friday");
        break;
      case "Saturday":
        System.out.println("Saturday");
        break;
      case "Sunday":
        System.out.println("Sunday");
        break;
    }
    //switch statement with arrow(java-14)
    switch (day) {
      case 1 -> {System.out.println("Monday");
        System.out.println("Today is Monday");
        System.out.println("Have a nice day");
      }
      case 2 -> System.out.println("Tuesday");
      case 3 -> System.out.println("Wednesday");
      case 4 -> System.out.println("Thursday");
      case 5 -> System.out.println("Friday");
      case 6 -> System.out.println("Saturday");
      case 7 -> System.out.println("Sunday");
    }
  }
  
}
