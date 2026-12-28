package io.yourtv.home;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

final class HttpText {
    private HttpText() {}

    static String read(InputStream in) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[8192];
        int n;
        int total = 0;
        while ((n = in.read(buffer)) > 0) {
            total += n;
            if (total > 4 * 1024 * 1024) throw new IOException("API response too large");
            out.write(buffer, 0, n);
        }
        return out.toString(StandardCharsets.UTF_8.name());
    }
}
