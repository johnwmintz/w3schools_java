public class Classes_objects {
    int x = 5;
    int y = 12;

  public static void main(String[] args) {
    Classes_objects myObj1 = new Classes_objects();  // Object 1
    Classes_objects myObj2 = new Classes_objects();  // Object 2
    System.out.println(myObj1.x);
    System.out.println(myObj2.y);

    Classes_objects myObj3 = new Classes_objects();
    myObj3.x = 25; // x is now 25
    myObj3.y = 35;
    System.out.println(myObj3.x);
    System.out.println(myObj3.y);
  }

}
