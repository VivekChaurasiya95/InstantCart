package in.swiggy.android.screenshotcapture.kit;

import com.payu.threedsui.constants.UIConstant;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a z = new a(false, 0, 1080, 60, ImageFormat.WEBP, 30720, 15, 30, 2097152, 172800000, 30, 2, 100, 2, true, true, 10, 512000, 30000, EmptySet.f87282a, UIConstant.DOUBLE_CLICK_TIME_INTERVAL, UIConstant.DOUBLE_CLICK_TIME_INTERVAL, 600, false, p0.c());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f63315a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f63316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f63317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageFormat f63318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f63319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f63320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f63321h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f63322i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f63323j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f63324k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f63325l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f63326m;
    public final int n;
    public final boolean o;
    public final boolean p;
    public final int q;
    public final long r;
    public final long s;
    public final Set t;
    public final long u;
    public final long v;
    public final long w;
    public final boolean x;
    public final Map y;

    public a(boolean z2, int i2, int i3, int i4, ImageFormat imageFormat, long j2, int i5, int i6, long j3, long j4, int i7, int i8, int i9, int i10, boolean z3, boolean z4, int i11, long j5, long j6, Set set, long j7, long j8, long j9, boolean z5, Map map) {
        imageFormat.getClass();
        set.getClass();
        map.getClass();
        this.f63315a = z2;
        this.b = i2;
        this.f63316c = i3;
        this.f63317d = i4;
        this.f63318e = imageFormat;
        this.f63319f = j2;
        this.f63320g = i5;
        this.f63321h = i6;
        this.f63322i = j3;
        this.f63323j = j4;
        this.f63324k = i7;
        this.f63325l = i8;
        this.f63326m = i9;
        this.n = i10;
        this.o = z3;
        this.p = z4;
        this.q = i11;
        this.r = j5;
        this.s = j6;
        this.t = set;
        this.u = j7;
        this.v = j8;
        this.w = j9;
        this.x = z5;
        this.y = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f63315a == aVar.f63315a && this.b == aVar.b && this.f63316c == aVar.f63316c && this.f63317d == aVar.f63317d && this.f63318e == aVar.f63318e && this.f63319f == aVar.f63319f && this.f63320g == aVar.f63320g && this.f63321h == aVar.f63321h && this.f63322i == aVar.f63322i && this.f63323j == aVar.f63323j && this.f63324k == aVar.f63324k && this.f63325l == aVar.f63325l && this.f63326m == aVar.f63326m && this.n == aVar.n && this.o == aVar.o && this.p == aVar.p && this.q == aVar.q && this.r == aVar.r && this.s == aVar.s && Intrinsics.e(this.t, aVar.t) && this.u == aVar.u && this.v == aVar.v && this.w == aVar.w && this.x == aVar.x && Intrinsics.e(this.y, aVar.y);
    }

    public final int hashCode() {
        return this.y.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.compose.ui.unit.a.c(this.t, androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.q, defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.n, androidx.camera.camera2.internal.l.b(this.f63326m, androidx.camera.camera2.internal.l.b(this.f63325l, androidx.camera.camera2.internal.l.b(this.f63324k, androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.f63321h, androidx.camera.camera2.internal.l.b(this.f63320g, androidx.camera.camera2.internal.l.c((this.f63318e.hashCode() + androidx.camera.camera2.internal.l.b(this.f63317d, androidx.camera.camera2.internal.l.b(this.f63316c, androidx.camera.camera2.internal.l.b(this.b, Boolean.hashCode(this.f63315a) * 31, 31), 31), 31)) * 31, 31, this.f63319f), 31), 31), 31, this.f63322i), 31, this.f63323j), 31), 31), 31), 31), 31, this.o), 31, this.p), 31), 31, this.r), 31, this.s), 31), 31, this.u), 31, this.v), 31, this.w), 31, this.x);
    }

    public final String toString() {
        StringBuilder sbI = com.google.android.gms.internal.ads.a.i("CaptureConfig(enabled=", ", samplingPercent=", this.b, ", maxLongEdgePx=", this.f63315a);
        androidx.camera.camera2.internal.l.B(this.f63316c, this.f63317d, ", quality=", ", format=", sbI);
        sbI.append(this.f63318e);
        sbI.append(", maxFileSizeBytes=");
        sbI.append(this.f63319f);
        androidx.compose.ui.unit.a.r(this.f63320g, this.f63321h, ", maxCapturesPerSession=", ", maxQueueSize=", sbI);
        androidx.camera.camera2.internal.l.C(this.f63322i, ", maxDiskBytes=", ", retentionMs=", sbI);
        sbI.append(this.f63323j);
        sbI.append(", maxCapturesPerDay=");
        sbI.append(this.f63324k);
        androidx.compose.ui.unit.a.r(this.f63325l, this.f63326m, ", maxCapturesPerScreenPerDay=", ", dailyDeviceSamplingPercent=", sbI);
        sbI.append(", maxUploadAttempts=");
        sbI.append(this.n);
        sbI.append(", wifiOnlyUpload=");
        sbI.append(this.o);
        sbI.append(", wifiOnlyBackgroundSync=");
        sbI.append(this.p);
        sbI.append(", uploadBatchSize=");
        sbI.append(this.q);
        androidx.camera.camera2.internal.l.C(this.r, ", maxUploadBatchBytes=", ", uploadFlushIntervalMs=", sbI);
        sbI.append(this.s);
        sbI.append(", deniedScreens=");
        sbI.append(this.t);
        androidx.camera.camera2.internal.l.C(this.u, ", periodicCaptureIntervalMs=", ", minCaptureIntervalMs=", sbI);
        sbI.append(this.v);
        androidx.camera.camera2.internal.l.C(this.w, ", maxShimmerDelayMs=", ", enableSoftwareBitmapCopy=", sbI);
        sbI.append(this.x);
        sbI.append(", extraParams=");
        sbI.append(this.y);
        sbI.append(")");
        return sbI.toString();
    }
}
