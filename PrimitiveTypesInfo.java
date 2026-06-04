public class PrimitiveTypesInfo {
    public static void main(String[] args) {
        System.out.println("Java primitive data types: size and range");
        System.out.println();

        System.out.println("byte:");
        System.out.println("  size = " + Byte.SIZE + " bits");
        System.out.println("  range = " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);
        System.out.println();

        System.out.println("short:");
        System.out.println("  size = " + Short.SIZE + " bits");
        System.out.println("  range = " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);
        System.out.println();

        System.out.println("int:");
        System.out.println("  size = " + Integer.SIZE + " bits");
        System.out.println("  range = " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println();

        System.out.println("long:");
        System.out.println("  size = " + Long.SIZE + " bits");
        System.out.println("  range = " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);
        System.out.println();

        System.out.println("float:");
        System.out.println("  size = " + Float.SIZE + " bits");
        System.out.println("  range = " + Float.MIN_VALUE + " to " + Float.MAX_VALUE);
        System.out.println();

        System.out.println("double:");
        System.out.println("  size = " + Double.SIZE + " bits");
        System.out.println("  range = " + Double.MIN_VALUE + " to " + Double.MAX_VALUE);
        System.out.println();

        System.out.println("char:");
        System.out.println("  size = " + Character.SIZE + " bits");
        System.out.println("  range = " + (int) Character.MIN_VALUE + " to " + (int) Character.MAX_VALUE);
        System.out.println();

        System.out.println("boolean:");
        System.out.println("  size = not precisely defined by Java specification");
        System.out.println("  range = true or false");
    }
}
