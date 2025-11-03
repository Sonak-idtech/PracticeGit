public class VariableDataType {

    public static void main(String[] args) {
        int age = 25;
        float price = 19.99F;
        char initial = 'A';
        boolean isStudent = true;
        System.out.println("age = " + age);
        System.out.println("price = " + price);
        System.out.println("initial = " + initial);
        System.out.println("isStudent = " + isStudent);

        byte vByte= -112;
        short vShort = 12345;
        int vInt = 1234567;
        long vLong = 1234567890;
        float vFloat = 23.1F;
        double vDouble = 123.456;
        System.out.println("Byte = " + vByte);
        System.out.println("Short = " + vShort);
        System.out.println("Int = " + vInt);
        System.out.println("Long = " + vLong);
        System.out.println("Float = " + vFloat);
        System.out.println("Double = " + vDouble);

        int sumInt = vByte + vShort;
        System.out.println("Sum of Byte and Short: sumInt = " + sumInt);

        short sumShort = (short) (vLong * vInt);
        System.out.println("Multiplying of Long and İnt: sumShort = " + sumShort);

        long sumLong = (long) (vFloat - vByte);
        System.out.println("The subtraction of Float and Byte: sumLong = " + sumLong);

        String myFullName = "Sona Karimova";
        System.out.println("myFullName = " + myFullName);

        double vCastDouble = 12.99;
        int vCastInt = (int) vCastDouble;
        System.out.println("Value of double: vCastDouble = " + vCastDouble);
        System.out.println("Casting Double to Int: vCastInt = " + vCastInt);

        float vCastFloat = 4.45F;
        double vCastDouble2 = vCastFloat;
        System.out.println("Value of float: vCastFloat = " + vCastFloat);
        System.out.println("Casting Float to Double: vCastDouble2 = " + vCastDouble2);

        char vCastChar = 'A';
        int vAsciiCast = (int) vCastChar;
        System.out.println("Value of char: vAsciiCast = " + vAsciiCast);

        boolean isAdult = true, hasDrivingLicense = false;
        System.out.println("isAdult= " + isAdult);
        System.out.println("hasDrivingLicense= " + hasDrivingLicense);

    }

}
