public class Print_Numbers2 {
  public static void main(String[] args) {
    int x = 5;
    int y = 6;
    int z = 50;
    System.out.println(x + y + z); // 61
    //Below is final variable.  Its common to write variable name in all caps
    final int MINUTES_PER_HOUR = 60;
    final int BIRTHYEAR = 1980;
    System.out.println(MINUTES_PER_HOUR);
    System.out.println(BIRTHYEAR);

    //floats and doubles
    float myNum = 5.75f;
    System.out.println(myNum);

    double myNum2 = 19.99d;
    System.out.println(myNum2);

    //using the var keyword
    var myNum3 = 5;         // int
    var myDouble = 9.98;   // double
    var myChar = 'D';      // char
    var myBoolean = true;  // boolean
    var myString = "Hello"; // String

    System.out.println(myNum3);
    System.out.println(myDouble);
    System.out.println(myChar);
    System.out.println(myBoolean);
    System.out.println(myString);
  }
}
