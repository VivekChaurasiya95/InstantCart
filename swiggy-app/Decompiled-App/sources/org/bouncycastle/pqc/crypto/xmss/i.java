package org.bouncycastle.pqc.crypto.xmss;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class i {
    public static final Map b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f89949a;

    static {
        HashMap map = new HashMap();
        map.put(a(32, 67, "SHA-256"), new i(16777217, "WOTSP_SHA2-256_W16"));
        map.put(a(64, 131, "SHA-512"), new i(33554434, "WOTSP_SHA2-512_W16"));
        map.put(a(32, 67, "SHAKE128"), new i(50331651, "WOTSP_SHAKE128_W16"));
        map.put(a(64, 131, "SHAKE256"), new i(67108868, "WOTSP_SHAKE256_W16"));
        b = Collections.unmodifiableMap(map);
    }

    public i(int i2, String str) {
        this.f89949a = str;
    }

    public static String a(int i2, int i3, String str) {
        return str + "-" + i2 + "-16-" + i3;
    }

    public final String toString() {
        return this.f89949a;
    }
}
