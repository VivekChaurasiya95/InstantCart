package org.apache.commons.io.charset;

import com.newrelic.com.google.flatbuffers.a;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes8.dex */
public final class CharsetEncoders {
    private CharsetEncoders() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CharsetEncoder lambda$toCharsetEncoder$0() {
        return Charset.defaultCharset().newEncoder();
    }

    public static CharsetEncoder toCharsetEncoder(CharsetEncoder charsetEncoder) {
        return toCharsetEncoder(charsetEncoder, new a(4));
    }

    public static CharsetEncoder toCharsetEncoder(CharsetEncoder charsetEncoder, Supplier<CharsetEncoder> supplier) {
        return charsetEncoder != null ? charsetEncoder : supplier.get();
    }
}
