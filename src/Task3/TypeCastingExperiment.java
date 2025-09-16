package Task3;

public class TypeCastingExperiment {
    public static void main(String[] args) {
        System.out.println("=== EKSPERIMEN TYPE CASTING ===");

        // 1. Implicit Casting (Widening)
        int intValue = 100;
        long longValue = intValue; // Automatic conversion
        double doubleValue = longValue; // Automatic conversion

        System.out.println("Implicit Casting:");
        System.out.println("int: " + intValue + " -> long: " + longValue + " -> double: " + doubleValue);

        // 2. Explicit Casting (Narrowing) - Tanpa Data Loss
        double preciseValue = 123.0;
        int convertedInt = (int) preciseValue;

        System.out.println("Explicit Casting (no data loss):");
        System.out.println("double: " + preciseValue + " -> int: " + convertedInt);

        // 3. Explicit Casting - Dengan Data Loss
        double decimalValue = 123.789;
        int truncatedInt = (int) decimalValue;

        System.out.println("Explicit Casting (with data loss):");
        System.out.println("double: " + decimalValue + " -> int: " + truncatedInt);

        // 4. Overflow Example
        int largeInt = 300;
        byte overflowByte = (byte) largeInt;

        System.out.println("Overflow Example:");
        System.out.println("int: " + largeInt + " -> byte: " + overflowByte);

        // TODO: Eksperimen dengan kasus-kasus berikut:
        // 5. Convert long ke int dengan nilai besar
        long precisevalue = 123456789;
        int convertedint = (int) precisevalue;

        System.out.println("long to int: ");
        System.out.println("long: " + precisevalue + " -> int: " + convertedint);

        // 6. Convert float ke int
        float Precisevalue = 100;
        int Convertedint = (int) Precisevalue;

        System.out.println("float to int: ");
        System.out.println("Float: " + Precisevalue + " -> int: " + Convertedint);

        // 7. Convert double ke float
        double PrecisevaluE = 12240.123456;
        float ConvertedinT = (float) PrecisevaluE;

        System.out.println("double to float: ");
        System.out.println("Double: " + PrecisevaluE + " -> Float: " + ConvertedinT);

        // Analisis kapan terjadi data loss dan kapan tidak
    }
}

