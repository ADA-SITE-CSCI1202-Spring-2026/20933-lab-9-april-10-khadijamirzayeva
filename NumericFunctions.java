public class NumericFunctions {
    public static <T extends Number> double reciprocal(T num) {
        return 1.0 / num.doubleValue();
    }

    public static <T extends Number> double fractionalPart(T num) {
        double value = num.doubleValue();
        return value - Math.floor(value);
    }

    public static <T extends Number, U extends Number> boolean absoluteEqual(T a, U b) {
        return Math.abs(a.doubleValue()) == Math.abs(b.doubleValue());
    }

    public static void main(String[] args) {
        System.out.println(reciprocal(7));
        System.out.println(fractionalPart(9.81));
        System.out.println(absoluteEqual(3.14, -3.14f));
    }
}