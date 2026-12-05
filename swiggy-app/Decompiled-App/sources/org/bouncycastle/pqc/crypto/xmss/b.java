package org.bouncycastle.pqc.crypto.xmss;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f89933c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89934a;
    public final String b;

    static {
        HashMap map = new HashMap();
        map.put(a(32, 16, 67, 10, "SHA-256"), new b(1, "XMSS_SHA2_10_256"));
        map.put(a(32, 16, 67, 16, "SHA-256"), new b(2, "XMSS_SHA2_16_256"));
        map.put(a(32, 16, 67, 20, "SHA-256"), new b(3, "XMSS_SHA2_20_256"));
        map.put(a(64, 16, 131, 10, "SHA-512"), new b(4, "XMSS_SHA2_10_512"));
        map.put(a(64, 16, 131, 16, "SHA-512"), new b(5, "XMSS_SHA2_16_512"));
        map.put(a(64, 16, 131, 20, "SHA-512"), new b(6, "XMSS_SHA2_20_512"));
        map.put(a(32, 16, 67, 10, "SHAKE128"), new b(7, "XMSS_SHAKE_10_256"));
        map.put(a(32, 16, 67, 16, "SHAKE128"), new b(8, "XMSS_SHAKE_16_256"));
        map.put(a(32, 16, 67, 20, "SHAKE128"), new b(9, "XMSS_SHAKE_20_256"));
        map.put(a(64, 16, 131, 10, "SHAKE256"), new b(10, "XMSS_SHAKE_10_512"));
        map.put(a(64, 16, 131, 16, "SHAKE256"), new b(11, "XMSS_SHAKE_16_512"));
        map.put(a(64, 16, 131, 20, "SHAKE256"), new b(12, "XMSS_SHAKE_20_512"));
        f89933c = Collections.unmodifiableMap(map);
    }

    public b(int i2, String str) {
        this.f89934a = i2;
        this.b = str;
    }

    public static String a(int i2, int i3, int i4, int i5, String str) {
        return str + "-" + i2 + "-" + i3 + "-" + i4 + "-" + i5;
    }

    public final String toString() {
        return this.b;
    }
}
