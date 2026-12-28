package io.yourtv.home;

import org.junit.Test;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class AuditFixesTest {
    @Test public void rejectsOversizedApiResponse() throws Exception {
        byte[] tooLarge = new byte[4 * 1024 * 1024 + 1];
        try {
            HttpText.read(new ByteArrayInputStream(tooLarge));
            fail("large API response was accepted");
        } catch (IOException e) {
            assertTrue(e.getMessage().contains("too large"));
        }
    }

    @Test public void readsApiResponseWithinLimit() throws Exception {
        String json = "{\"ok\":true}";
        assertEquals(json, HttpText.read(new ByteArrayInputStream(json.getBytes(StandardCharsets.UTF_8))));
    }

    @Test public void safeComponentAcceptsOnlyPackageSlashActivity() {
        assertEquals("com.example.home/.MainActivity", HomeMode.safeComponent("com.example.home/.MainActivity"));
        assertEquals("", HomeMode.safeComponent("; rm -rf /"));
        assertEquals("", HomeMode.safeComponent("com.example.home"));
    }
}
