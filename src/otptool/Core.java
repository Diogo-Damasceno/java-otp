package otptool;

import java.util.Base64;
import java.nio.charset.StandardCharsets;

/** Codificador base64 (uso autorizado). */
public class Core {
    private static final java.nio.charset.Charset CS = StandardCharsets.UTF_8;

    public static String encode(String s) {
        if (s == null) {
            throw new IllegalArgumentException("input nao pode ser nulo");
        }
        if (s.isEmpty()) {
            return "";
        }
        return Base64.getEncoder().encodeToString(s.getBytes(CS));
    }

    public static String decode(String s) {
        if (s == null) {
            throw new IllegalArgumentException("input nao pode ser nulo");
        }
        if (s.isEmpty()) {
            return "";
        }
        return new String(Base64.getDecoder().decode(s), CS);
    }
}
