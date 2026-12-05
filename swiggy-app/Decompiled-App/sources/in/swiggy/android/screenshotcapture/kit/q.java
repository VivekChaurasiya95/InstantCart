package in.swiggy.android.screenshotcapture.kit;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class q {

    @NotNull
    public static final p Companion = new p();
    public static final Lazy[] t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63362a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f63363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CaptureTrigger f63364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f63365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f63366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f63367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f63368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f63369i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f63370j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f63371k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f63372l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f63373m;
    public final int n;
    public final int o;
    public final int p;
    public final Map q;
    public final y r;
    public final Map s;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        t = new Lazy[]{null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.pnrscan_kit.l(16)), null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.pnrscan_kit.l(17)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.pnrscan_kit.l(18))};
    }

    public /* synthetic */ q(int i2, String str, long j2, String str2, CaptureTrigger captureTrigger, String str3, String str4, String str5, String str6, String str7, int i3, String str8, int i4, String str9, int i5, int i6, int i7, Map map, y yVar, Map map2) {
        if (131071 != (i2 & 131071)) {
            a2.b(i2, 131071, o.f63361a.getDescriptor());
            throw null;
        }
        this.f63362a = str;
        this.b = j2;
        this.f63363c = str2;
        this.f63364d = captureTrigger;
        this.f63365e = str3;
        this.f63366f = str4;
        this.f63367g = str5;
        this.f63368h = str6;
        this.f63369i = str7;
        this.f63370j = i3;
        this.f63371k = str8;
        this.f63372l = i4;
        this.f63373m = str9;
        this.n = i5;
        this.o = i6;
        this.p = i7;
        this.q = map;
        this.r = (131072 & i2) == 0 ? new y(false, 0) : yVar;
        this.s = (i2 & 262144) == 0 ? p0.c() : map2;
    }

    public final String a() {
        return this.f63362a;
    }

    public final String b() {
        return this.f63366f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f63362a, qVar.f63362a) && this.b == qVar.b && Intrinsics.e(this.f63363c, qVar.f63363c) && this.f63364d == qVar.f63364d && Intrinsics.e(this.f63365e, qVar.f63365e) && Intrinsics.e(this.f63366f, qVar.f63366f) && Intrinsics.e(this.f63367g, qVar.f63367g) && Intrinsics.e(this.f63368h, qVar.f63368h) && Intrinsics.e(this.f63369i, qVar.f63369i) && this.f63370j == qVar.f63370j && Intrinsics.e(this.f63371k, qVar.f63371k) && this.f63372l == qVar.f63372l && Intrinsics.e(this.f63373m, qVar.f63373m) && this.n == qVar.n && this.o == qVar.o && this.p == qVar.p && Intrinsics.e(this.q, qVar.q) && Intrinsics.e(this.r, qVar.r) && Intrinsics.e(this.s, qVar.s);
    }

    public final int hashCode() {
        return this.s.hashCode() + ((this.r.hashCode() + androidx.activity.a.d(this.q, androidx.camera.camera2.internal.l.b(this.p, androidx.camera.camera2.internal.l.b(this.o, androidx.camera.camera2.internal.l.b(this.n, defpackage.w.b(androidx.camera.camera2.internal.l.b(this.f63372l, defpackage.w.b(androidx.camera.camera2.internal.l.b(this.f63370j, defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((this.f63364d.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.c(this.f63362a.hashCode() * 31, 31, this.b), 31, this.f63363c)) * 31, 31, this.f63365e), 31, this.f63366f), 31, this.f63367g), 31, this.f63368h), 31, this.f63369i), 31), 31, this.f63371k), 31), 31, this.f63373m), 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "ScreenshotMetadata(screenshotId=", this.f63362a, ", capturedAtMs=");
        sbO.append(", screenName=");
        sbO.append(this.f63363c);
        sbO.append(", trigger=");
        sbO.append(this.f63364d);
        androidx.compose.ui.unit.a.z(sbO, ", deviceId=", this.f63365e, ", sessionId=", this.f63366f);
        androidx.compose.ui.unit.a.z(sbO, ", deviceModel=", this.f63367g, ", deviceManufacturer=", this.f63368h);
        sbO.append(", osVersion=");
        sbO.append(this.f63369i);
        sbO.append(", apiLevel=");
        sbO.append(this.f63370j);
        sbO.append(", appVersionName=");
        sbO.append(this.f63371k);
        sbO.append(", appVersionCode=");
        sbO.append(this.f63372l);
        sbO.append(", networkType=");
        sbO.append(this.f63373m);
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

    public q(String str, long j2, String str2, CaptureTrigger captureTrigger, String str3, String str4, String str5, String str6, String str7, int i2, String str8, int i3, String str9, int i4, int i5, int i6, Map map, y yVar, Map map2) {
        str.getClass();
        str2.getClass();
        captureTrigger.getClass();
        str3.getClass();
        str4.getClass();
        androidx.compose.ui.unit.a.w(str5, str6, str7, str8, str9);
        map.getClass();
        yVar.getClass();
        map2.getClass();
        this.f63362a = str;
        this.b = j2;
        this.f63363c = str2;
        this.f63364d = captureTrigger;
        this.f63365e = str3;
        this.f63366f = str4;
        this.f63367g = str5;
        this.f63368h = str6;
        this.f63369i = str7;
        this.f63370j = i2;
        this.f63371k = str8;
        this.f63372l = i3;
        this.f63373m = str9;
        this.n = i4;
        this.o = i5;
        this.p = i6;
        this.q = map;
        this.r = yVar;
        this.s = map2;
    }
}
