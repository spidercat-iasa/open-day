// Proof for the risk: a mistyped ID number lands on another child.
// Run:  java IdNumber.java

public class IdNumber {

    // Makes what was typed into nine digits: spaces off, zeros back on the left.
    // Returns null when it cannot be an ID number at all.
    static String tidy(String typed) {
        String digits = typed.trim();
        if (digits.isEmpty() || digits.length() > 9) return null;
        for (char c : digits.toCharArray()) {
            if (c < '0' || c > '9') return null;
        }
        while (digits.length() < 9) digits = "0" + digits;
        return digits;
    }

    // The last digit of an Israeli ID number is worked out from the other eight.
    // Digits are multiplied by 1, 2, 1, 2... A product above 9 has its two digits added.
    // The number is real only when the sum ends in 0.
    static boolean isReal(String typed) {
        String id = tidy(typed);
        if (id == null) return false;
        int sum = 0;
        for (int i = 0; i < 9; i++) {
            int product = (id.charAt(i) - '0') * (i % 2 == 0 ? 1 : 2);
            if (product > 9) product = product - 9;
            sum = sum + product;
        }
        return sum % 10 == 0;
    }

    static int failed = 0;

    static void check(String what, Object got, Object expected) {
        boolean ok = String.valueOf(got).equals(String.valueOf(expected));
        if (!ok) failed++;
        System.out.printf("%-4s %-52s got %s%n", ok ? "ok" : "FAIL", what, got);
    }

    public static void main(String[] args) {
        // Made-up numbers. 123456782 is built to pass the check.
        check("a number that passes", isReal("123456782"), true);
        check("the same with spaces around it", isReal(" 123456782 "), true);
        check("a leading zero that was lost comes back", tidy("12345674"), "012345674");
        check("... and the number still passes", isReal("12345674"), true);
        check("letters", isReal("12345678a"), false);
        check("ten digits", isReal("1234567820"), false);
        check("nothing typed", isReal(""), false);

        // The point of the check: how many slips of one digit does it catch?
        String good = "123456782";
        int slips = 0, caught = 0;
        for (int place = 0; place < 9; place++) {
            for (char digit = '0'; digit <= '9'; digit++) {
                if (digit == good.charAt(place)) continue;
                String slip = good.substring(0, place) + digit + good.substring(place + 1);
                slips++;
                if (!isReal(slip)) caught++;
            }
        }
        check("one wrong digit, every way to do it: caught", caught + " of " + slips, "81 of 81");

        // Two digits next to each other typed in the wrong order.
        int swaps = 0, swapsCaught = 0;
        for (int place = 0; place < 8; place++) {
            char[] c = good.toCharArray();
            if (c[place] == c[place + 1]) continue;
            char t = c[place]; c[place] = c[place + 1]; c[place + 1] = t;
            swaps++;
            if (!isReal(new String(c))) swapsCaught++;
        }
        System.out.println("     two digits swapped: caught " + swapsCaught + " of " + swaps);

        System.out.println(failed == 0 ? "\nAll checks passed." : "\n" + failed + " checks FAILED.");
    }
}
