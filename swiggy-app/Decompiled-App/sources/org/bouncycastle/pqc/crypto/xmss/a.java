package org.bouncycastle.pqc.crypto.xmss;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f89931c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89932a;
    public final String b;

    static {
        HashMap map = new HashMap();
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(1, "XMSSMT_SHA2_20/2_256", a("SHA-256", 32, 16, 67, 20, 2), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(2, "XMSSMT_SHA2_20/4_256", a("SHA-256", 32, 16, 67, 20, 4), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(3, "XMSSMT_SHA2_40/2_256", a("SHA-256", 32, 16, 67, 40, 2), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(4, "XMSSMT_SHA2_40/4_256", a("SHA-256", 32, 16, 67, 40, 2), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(5, "XMSSMT_SHA2_40/8_256", a("SHA-256", 32, 16, 67, 40, 4), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(6, "XMSSMT_SHA2_60/3_256", a("SHA-256", 32, 16, 67, 60, 8), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(7, "XMSSMT_SHA2_60/6_256", a("SHA-256", 32, 16, 67, 60, 6), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(8, "XMSSMT_SHA2_60/12_256", a("SHA-256", 32, 16, 67, 60, 12), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(9, "XMSSMT_SHA2_20/2_512", a("SHA-512", 64, 16, 131, 20, 2), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(10, "XMSSMT_SHA2_20/4_512", a("SHA-512", 64, 16, 131, 20, 4), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(11, "XMSSMT_SHA2_40/2_512", a("SHA-512", 64, 16, 131, 40, 2), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(12, "XMSSMT_SHA2_40/4_512", a("SHA-512", 64, 16, 131, 40, 4), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(13, "XMSSMT_SHA2_40/8_512", a("SHA-512", 64, 16, 131, 40, 8), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(14, "XMSSMT_SHA2_60/3_512", a("SHA-512", 64, 16, 131, 60, 3), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(15, "XMSSMT_SHA2_60/6_512", a("SHA-512", 64, 16, 131, 60, 6), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(16, "XMSSMT_SHA2_60/12_512", a("SHA-512", 64, 16, 131, 60, 12), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(17, "XMSSMT_SHAKE_20/2_256", a("SHAKE128", 32, 16, 67, 20, 2), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(18, "XMSSMT_SHAKE_20/4_256", a("SHAKE128", 32, 16, 67, 20, 4), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(19, "XMSSMT_SHAKE_40/2_256", a("SHAKE128", 32, 16, 67, 40, 2), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(20, "XMSSMT_SHAKE_40/4_256", a("SHAKE128", 32, 16, 67, 40, 4), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(21, "XMSSMT_SHAKE_40/8_256", a("SHAKE128", 32, 16, 67, 40, 8), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(22, "XMSSMT_SHAKE_60/3_256", a("SHAKE128", 32, 16, 67, 60, 3), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(23, "XMSSMT_SHAKE_60/6_256", a("SHAKE128", 32, 16, 67, 60, 6), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(24, "XMSSMT_SHAKE_60/12_256", a("SHAKE128", 32, 16, 67, 60, 12), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(25, "XMSSMT_SHAKE_20/2_512", a("SHAKE256", 64, 16, 131, 20, 2), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(26, "XMSSMT_SHAKE_20/4_512", a("SHAKE256", 64, 16, 131, 20, 4), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(27, "XMSSMT_SHAKE_40/2_512", a("SHAKE256", 64, 16, 131, 40, 2), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(28, "XMSSMT_SHAKE_40/4_512", a("SHAKE256", 64, 16, 131, 40, 4), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(29, "XMSSMT_SHAKE_40/8_512", a("SHAKE256", 64, 16, 131, 40, 8), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(30, "XMSSMT_SHAKE_60/3_512", a("SHAKE256", 64, 16, 131, 60, 3), map);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.d(31, "XMSSMT_SHAKE_60/6_512", a("SHAKE256", 64, 16, 131, 60, 6), map);
        map.put(a("SHAKE256", 64, 16, 131, 60, 12), new a(32, "XMSSMT_SHAKE_60/12_512"));
        f89931c = Collections.unmodifiableMap(map);
    }

    public a(int i2, String str) {
        this.f89932a = i2;
        this.b = str;
    }

    public static String a(String str, int i2, int i3, int i4, int i5, int i6) {
        if (str == null) {
            com.google.gson.internal.c.s("algorithmName == null");
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-");
        sb.append(i2);
        sb.append("-");
        sb.append(i3);
        androidx.compose.ui.unit.a.r(i4, i5, "-", "-", sb);
        return androidx.camera.camera2.internal.l.u(sb, "-", i6);
    }

    public final String toString() {
        return this.b;
    }
}
