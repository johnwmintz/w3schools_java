public class Type_Casting {
    public static void main(String[] args) {
        //wide casting
        int myInt = 9;
        double myDouble = myInt; // Automatic casting: int to double

        System.out.println(myInt);    // Outputs 9
        System.out.println(myDouble); // Outputs 9.0

        //narrow casting
        double myDouble2 = 9.78d;
        int myInt2 = (int) myDouble; // Manual casting: double to int

        System.out.println(myDouble2); // Outputs 9.78
        System.out.println(myInt2);    // Outputs 9
    }
}
