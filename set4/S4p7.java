import java.util.ArrayList;

public class S4p7{
    public static void main(String[] args) {
        // 1. Create an int variable
        int primitiveInt = 25;
        System.out.println("1. Primitive int: " + primitiveInt);

        // 2. Convert into an Integer object using autoboxing
        Integer wrapperInt = primitiveInt; 
        System.out.println("2. Autoboxed Integer object: " + wrapperInt);

        // 3. Convert the Integer object back into an int using unboxing
        int unboxedInt = wrapperInt; 
        System.out.println("3. Unboxed primitive int: " + unboxedInt);

        // 4. Store five integers in an ArrayList<Integer>
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10); // Autoboxing occurs automatically here
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        System.out.println("\n4. ArrayList elements: " + numbers);

        // 5. Calculate their sum and average
        int sum = 0;
        for (int num : numbers) { // Unboxing occurs automatically here
            sum += num;
        }
        double average = (double) sum / numbers.size();
        System.out.println("5. Sum: " + sum);
        System.out.println("   Average: " + average);

        // 6. Demonstrate Wrapper Class parsing and String conversion methods
        System.out.println("\n6. Wrapper Class Methods:");
        
        // Integer.parseInt(): Converts String to primitive int
        String intStr = "100";
        int parsedInt = Integer.parseInt(intStr);
        System.out.println("   Integer.parseInt(\"100\") + 50 = " + (parsedInt + 50));

        // Double.parseDouble(): Converts String to primitive double
        String doubleStr = "45.75";
        double parsedDouble = Double.parseDouble(doubleStr);
        System.out.println("   Double.parseDouble(\"45.75\") * 2 = " + (parsedDouble * 2));

        // Integer.toString(): Converts primitive int to String
        int numberToConvert = 999;
        String convertedStr = Integer.toString(numberToConvert);
        System.out.println("   Integer.toString(999) concatenated: " + convertedStr + " is now a String!");
    }
}

