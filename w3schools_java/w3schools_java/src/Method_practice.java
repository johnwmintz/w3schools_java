public class Method_practice {
    static void myMethod() {
    System.out.println("I just got executed!");
  }
    static void myMethod2(){
        System.out.println("It's me again");
    }
    // This is reference
    static void myMethod3(String fname) {
        System.out.println(fname + " Mintz");
  }

  //public static void main(String[] args) {
    //myMethod3("Gage");
    //myMethod3("Clay");
    //myMethod3("Gabe");
 // }

 //Check age arguement
 static void checkAge(int age) {

    // If age is less than 18, print "access denied"
    if (age < 18) {
      System.out.println("Access denied - You are not old enough!");

    // If age is greater than, or equal to, 18, print "access granted"
    } else {
      System.out.println("Access granted - You are old enough!");
    }

  }

  public static void main(String[] args) {
    myMethod();
    myMethod2();
    myMethod();
    myMethod();
    myMethod();
    myMethod();
    myMethod2();
    myMethod3("Gage");
    myMethod3("Clay");
    myMethod3("Gabe");
    checkAge(55);
  }
}
