package otptool;

public class CoreTest {
    static int failures = 0;
    static void check(String n, boolean ok) {
        System.out.println((ok ? "PASS" : "FAIL") + " " + n);
        if (!ok) failures++;
    }
    public static void main(String[] a) {
        check("roundtrip", Core.decode(Core.encode("oi")).equals("oi"));
        check("encode conhecido", Core.encode("oi").equals("b2k="));
        check("decode conhecido", Core.decode("b2k=").equals("oi"));
        if (failures > 0) System.exit(1);
    }
}
