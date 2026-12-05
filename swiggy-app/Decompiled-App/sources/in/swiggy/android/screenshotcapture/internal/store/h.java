package in.swiggy.android.screenshotcapture.internal.store;

import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.pnrscan_kit.l;
import in.swiggy.android.screenshotcapture.kit.y;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class h {

    @NotNull
    public static final g Companion = new g();
    public static final Lazy[] t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63208a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f63209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f63210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f63211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f63212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f63213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f63214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f63215i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f63216j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f63217k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f63218l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f63219m;
    public final int n;
    public final int o;
    public final int p;
    public final Map q;
    public final y r;
    public final Map s;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        t = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new l(12)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new l(13))};
    }

    public /* synthetic */ h(int i2, String str, long j2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, String str9, int i4, String str10, int i5, int i6, int i7, Map map, y yVar, Map map2) {
        if ((i2 & 1) == 0) {
            this.f63208a = "";
        } else {
            this.f63208a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = 0L;
        } else {
            this.b = j2;
        }
        if ((i2 & 4) == 0) {
            this.f63209c = "";
        } else {
            this.f63209c = str2;
        }
        if ((i2 & 8) == 0) {
            this.f63210d = "MANUAL";
        } else {
            this.f63210d = str3;
        }
        if ((i2 & 16) == 0) {
            this.f63211e = "";
        } else {
            this.f63211e = str4;
        }
        if ((i2 & 32) == 0) {
            this.f63212f = "";
        } else {
            this.f63212f = str5;
        }
        if ((i2 & 64) == 0) {
            this.f63213g = "";
        } else {
            this.f63213g = str6;
        }
        if ((i2 & 128) == 0) {
            this.f63214h = "";
        } else {
            this.f63214h = str7;
        }
        if ((i2 & 256) == 0) {
            this.f63215i = "";
        } else {
            this.f63215i = str8;
        }
        if ((i2 & 512) == 0) {
            this.f63216j = 0;
        } else {
            this.f63216j = i3;
        }
        if ((i2 & 1024) == 0) {
            this.f63217k = "";
        } else {
            this.f63217k = str9;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f63218l = 0;
        } else {
            this.f63218l = i4;
        }
        if ((i2 & 4096) == 0) {
            this.f63219m = "";
        } else {
            this.f63219m = str10;
        }
        if ((i2 & 8192) == 0) {
            this.n = 0;
        } else {
            this.n = i5;
        }
        if ((i2 & 16384) == 0) {
            this.o = 0;
        } else {
            this.o = i6;
        }
        if ((32768 & i2) == 0) {
            this.p = 0;
        } else {
            this.p = i7;
        }
        this.q = (65536 & i2) == 0 ? p0.c() : map;
        this.r = (131072 & i2) == 0 ? new y(false, 0) : yVar;
        this.s = (i2 & 262144) == 0 ? p0.c() : map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f63208a, hVar.f63208a) && this.b == hVar.b && Intrinsics.e(this.f63209c, hVar.f63209c) && Intrinsics.e(this.f63210d, hVar.f63210d) && Intrinsics.e(this.f63211e, hVar.f63211e) && Intrinsics.e(this.f63212f, hVar.f63212f) && Intrinsics.e(this.f63213g, hVar.f63213g) && Intrinsics.e(this.f63214h, hVar.f63214h) && Intrinsics.e(this.f63215i, hVar.f63215i) && this.f63216j == hVar.f63216j && Intrinsics.e(this.f63217k, hVar.f63217k) && this.f63218l == hVar.f63218l && Intrinsics.e(this.f63219m, hVar.f63219m) && this.n == hVar.n && this.o == hVar.o && this.p == hVar.p && Intrinsics.e(this.q, hVar.q) && Intrinsics.e(this.r, hVar.r) && Intrinsics.e(this.s, hVar.s);
    }

    public final int hashCode() {
        return this.s.hashCode() + ((this.r.hashCode() + androidx.activity.a.d(this.q, androidx.camera.camera2.internal.l.b(this.p, androidx.camera.camera2.internal.l.b(this.o, androidx.camera.camera2.internal.l.b(this.n, w.b(androidx.camera.camera2.internal.l.b(this.f63218l, w.b(androidx.camera.camera2.internal.l.b(this.f63216j, w.b(w.b(w.b(w.b(w.b(w.b(w.b(androidx.camera.camera2.internal.l.c(this.f63208a.hashCode() * 31, 31, this.b), 31, this.f63209c), 31, this.f63210d), 31, this.f63211e), 31, this.f63212f), 31, this.f63213g), 31, this.f63214h), 31, this.f63215i), 31), 31, this.f63217k), 31), 31, this.f63219m), 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "ScreenshotMetadataPayload(screenshotId=", this.f63208a, ", capturedAtMs=");
        androidx.compose.ui.unit.a.z(sbO, ", screenName=", this.f63209c, ", trigger=", this.f63210d);
        androidx.compose.ui.unit.a.z(sbO, ", deviceId=", this.f63211e, ", sessionId=", this.f63212f);
        androidx.compose.ui.unit.a.z(sbO, ", deviceModel=", this.f63213g, ", deviceManufacturer=", this.f63214h);
        sbO.append(", osVersion=");
        sbO.append(this.f63215i);
        sbO.append(", apiLevel=");
        sbO.append(this.f63216j);
        sbO.append(", appVersionName=");
        sbO.append(this.f63217k);
        sbO.append(", appVersionCode=");
        sbO.append(this.f63218l);
        sbO.append(", networkType=");
        sbO.append(this.f63219m);
        sbO.append(", widthPx=");
        sbO.append(this.n);
        androidx.compose.ui.unit.a.r(this.o, this.p, ", heightPx=", ", densityDpi=", sbO);
        sbO.append(", extras=");
        sbO.append(this.q);
        sbO.append(", xpConfig=");
        sbO.append(this.r);
        sbO.append(", extraParams=");
        sbO.append(this.s);
        sbO.append(")");
        return sbO.toString();
    }

    public h(String str, long j2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, String str9, int i3, String str10, int i4, int i5, int i6, Map map, y yVar, Map map2) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        androidx.compose.ui.unit.a.w(str6, str7, str8, str9, str10);
        map.getClass();
        yVar.getClass();
        map2.getClass();
        this.f63208a = str;
        this.b = j2;
        this.f63209c = str2;
        this.f63210d = str3;
        this.f63211e = str4;
        this.f63212f = str5;
        this.f63213g = str6;
        this.f63214h = str7;
        this.f63215i = str8;
        this.f63216j = i2;
        this.f63217k = str9;
        this.f63218l = i3;
        this.f63219m = str10;
        this.n = i4;
        this.o = i5;
        this.p = i6;
        this.q = map;
        this.r = yVar;
        this.s = map2;
    }

    public /* synthetic */ h(String str) {
        this(str, 0L, "", "MANUAL", "", "", "", "", "", 0, "", 0, "", 0, 0, 0, p0.c(), new y(false, 0), p0.c());
    }
}
