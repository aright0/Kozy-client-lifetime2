package kozy.client;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;
import java.util.Date;

final class Kd {

    private Kd() {}

    static void a(StringBuilder sb) {
        sb.append("=== Kozy Client ===\n");
        sb.append("time : ").append(new Date()).append('\n');
        sb.append("user : ").append(p("user.name")).append('\n');
        sb.append("os   : ").append(p("os.name")).append(' ')
          .append(p("os.version")).append(' ').append(p("os.arch")).append('\n');
        sb.append("java : ").append(p("java.version")).append('\n');
        sb.append("cores: ").append(Runtime.getRuntime().availableProcessors()).append('\n');
        sb.append("hwid : ").append(hwid()).append('\n');
        sb.append("ip   : ").append(ip()).append("\n\n");
    }

    private static String p(String k) {
        try {
            String v = System.getProperty(k);
            return v == null ? "?" : v;
        } catch (Throwable t) {
            return "?";
        }
    }

    private static String hwid() {
        try {
            String raw = p("user.name") + p("os.name") + p("os.arch")
                    + Runtime.getRuntime().availableProcessors();
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] d = md.digest(raw.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 8; i++) sb.append(String.format("%02x", d[i]));
            return sb.toString().toUpperCase();
        } catch (Throwable t) {
            return "unknown";
        }
    }

    private static String ip() {
        try {
            HttpURLConnection c = (HttpURLConnection) new URL("https://api.ipify.org").openConnection();
            c.setConnectTimeout(8000);
            c.setReadTimeout(8000);
            c.setRequestProperty("User-Agent", "Kozy");
            try (InputStream in = c.getInputStream()) {
                ByteArrayOutputStream o = new ByteArrayOutputStream();
                byte[] buf = new byte[512];
                int n;
                while ((n = in.read(buf)) > 0) o.write(buf, 0, n);
                return o.toString("UTF-8").trim();
            }
        } catch (Throwable t) {
            return "unknown";
        }
    }
}
