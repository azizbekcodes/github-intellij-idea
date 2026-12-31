public class Variables {
    static void main() {
        int a=1025;  // 4 bytes. -2 billion to 2 billion. primitive
        boolean d=true; // 1 bit. true or false.
        byte e=101;  // 1 byte. -128 to 127.
        short f=14; // 2 bytes. -32768 to 32767.
        long g=1235680; // 8 bytes. -9 quintillion to 9 quintillion.
        float k=3.12f; // 4 bytes. fractional number 6-7 digits.
        double r=251.487; // 8 bytes. fractional number 15 digits.
        char symbol='$'; // 2 bytes. single character.
        String name="John"; // varies. a sequence of characters " ".
        System.out.println("integer "+a);
        System.out.println("boolean "+d);
        System.out.println("byte "+e);
        System.out.println("short "+f);
        System.out.println("long "+g);
        System.out.println("float "+k);
        System.out.println("double "+r);
        System.out.println("symbol "+symbol);
        System.out.println("name "+name);

    }
}
