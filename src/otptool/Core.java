package otptool;

import java.util.Base64;
import java.nio.charset.StandardCharsets;

/** Codificador base64 (uso autorizado). */
public class Core {
    public static String encode(String s) {
        return Base64.getEncoder().encodeToString(s.getBytes(StandardCharsets.UTF_8));
    }
    public static String decode(String s) {
        return new String(Base64.getDecoder().decode(s), StandardCharsets.UTF_8);
    }
}
