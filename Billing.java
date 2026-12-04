
public class Billing {

    // Convert rupees into paise
    static long toPaise(String rupees) {
        String[] parts = rupees.split("\\.");

        long whole = Long.parseLong(parts[0]);
        long fraction = parts.length > 1
                ? Long.parseLong((parts[1] + "00").substring(0, 2))
                : 0;

        return whole * 100 + fraction;
    }

    // Apply discount
    static long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    // Add GST
    static long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    // Convert paise into rupees format
    static String format(long paise) {
        return "Rs. " + (paise / 100) + "."
                + String.format("%02d", paise % 100);
    }

    public static void main(String[] args) {

        // 0.1 + 0.2 example
        long a = toPaise("0.10");
        
        long b = toPaise("0.20");

        long sum = a + b;

        System.out.println("0.1 + 0.2 = " + format(sum));

        // Three items
        long item1 = toPaise("100.00");
        long item2 = toPaise("200.00");
        long item3 = toPaise("300.00");

        long total = item1 + item2 + item3;

        System.out.println("Original Total: " + format(total));

        // 12% discount
        long discounted = applyDiscount(total, 12);

        System.out.println("After Discount: " + format(discounted));

        // 18% GST
        long finalAmount = addGst(discounted, 18);

        System.out.println("Final Bill: " + format(finalAmount));
    }
}
