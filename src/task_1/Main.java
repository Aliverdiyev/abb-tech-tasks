package task_1;

public class Main {
    public static void main(String[] args) {
//  1. Declare an int primitive variable and an Integer wrapper variable
        int primitiveInt = 10;
        Integer wrapperInt;

//  2. Assign the int value to the Integer variable (autoboxing)
        wrapperInt = primitiveInt;

//  3. Declare another Integer wrapper variable and assign it a value
        Integer anotherWrapperInt = 100;

//  4. Assign the Integer value to an int variable (unboxing)
        int unboxedInt = anotherWrapperInt;

//  Display results
        System.out.println("Autoboxed Integer: " + wrapperInt);
        System.out.println("Unboxed int: " + unboxedInt);
    }
}