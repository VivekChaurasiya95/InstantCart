package in.swiggy.android.screenshotcapture.internal.config;

import com.appsflyer.internal.k;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threedsui.constants.UIConstant;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.pnrscan_kit.l;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class g {

    @NotNull
    public static final f Companion = new f();
    public static final Lazy[] w = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l(11)), null, null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f63067a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f63068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f63069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f63070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f63071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f63072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f63073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f63074i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f63075j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f63076k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f63077l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f63078m;
    public final boolean n;
    public final int o;
    public final long p;
    public final long q;
    public final List r;
    public final long s;
    public final long t;
    public final long u;
    public final boolean v;

    public g(int i2, int i3, int i4, String str, long j2, int i5, int i6, long j3, int i7, int i8, int i9, int i10, int i11, boolean z, boolean z2, int i12, long j4, long j5, List list, long j6, long j7, long j8, boolean z3) {
        this.f63067a = (i2 & 1) == 0 ? 1080 : i3;
        if ((i2 & 2) == 0) {
            this.b = 60;
        } else {
            this.b = i4;
        }
        if ((i2 & 4) == 0) {
            this.f63068c = "WEBP";
        } else {
            this.f63068c = str;
        }
        if ((i2 & 8) == 0) {
            this.f63069d = 30720L;
        } else {
            this.f63069d = j2;
        }
        if ((i2 & 16) == 0) {
            this.f63070e = 15;
        } else {
            this.f63070e = i5;
        }
        if ((i2 & 32) == 0) {
            this.f63071f = 30;
        } else {
            this.f63071f = i6;
        }
        if ((i2 & 64) == 0) {
            this.f63072g = 2097152L;
        } else {
            this.f63072g = j3;
        }
        if ((i2 & 128) == 0) {
            this.f63073h = 1;
        } else {
            this.f63073h = i7;
        }
        if ((i2 & 256) == 0) {
            this.f63074i = 2;
        } else {
            this.f63074i = i8;
        }
        if ((i2 & 512) == 0) {
            this.f63075j = 30;
        } else {
            this.f63075j = i9;
        }
        if ((i2 & 1024) == 0) {
            this.f63076k = 2;
        } else {
            this.f63076k = i10;
        }
        this.f63077l = (i2 & Barcode.FORMAT_PDF417) == 0 ? 100 : i11;
        if ((i2 & 4096) == 0) {
            this.f63078m = true;
        } else {
            this.f63078m = z;
        }
        if ((i2 & 8192) == 0) {
            this.n = true;
        } else {
            this.n = z2;
        }
        this.o = (i2 & 16384) == 0 ? 10 : i12;
        this.p = (32768 & i2) == 0 ? 512000L : j4;
        this.q = (65536 & i2) == 0 ? 30000L : j5;
        this.r = (131072 & i2) == 0 ? EmptyList.f87280a : list;
        if ((262144 & i2) == 0) {
            this.s = UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
        } else {
            this.s = j6;
        }
        if ((524288 & i2) == 0) {
            this.t = UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
        } else {
            this.t = j7;
        }
        this.u = (1048576 & i2) == 0 ? 600L : j8;
        this.v = (i2 & 2097152) == 0 ? false : z3;
    }

    public final int a() {
        return this.f63077l;
    }

    public final List b() {
        return this.r;
    }

    public final boolean c() {
        return this.v;
    }

    public final String d() {
        return this.f63068c;
    }

    public final int e() {
        return this.f63075j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f63067a == gVar.f63067a && this.b == gVar.b && Intrinsics.e(this.f63068c, gVar.f63068c) && this.f63069d == gVar.f63069d && this.f63070e == gVar.f63070e && this.f63071f == gVar.f63071f && this.f63072g == gVar.f63072g && this.f63073h == gVar.f63073h && this.f63074i == gVar.f63074i && this.f63075j == gVar.f63075j && this.f63076k == gVar.f63076k && this.f63077l == gVar.f63077l && this.f63078m == gVar.f63078m && this.n == gVar.n && this.o == gVar.o && this.p == gVar.p && this.q == gVar.q && Intrinsics.e(this.r, gVar.r) && this.s == gVar.s && this.t == gVar.t && this.u == gVar.u && this.v == gVar.v;
    }

    public final int f() {
        return this.f63076k;
    }

    public final int g() {
        return this.f63070e;
    }

    public final long h() {
        return this.f63072g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.v) + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.o, w.c(w.c(androidx.camera.camera2.internal.l.b(this.f63077l, androidx.camera.camera2.internal.l.b(this.f63076k, androidx.camera.camera2.internal.l.b(this.f63075j, androidx.camera.camera2.internal.l.b(this.f63074i, androidx.camera.camera2.internal.l.b(this.f63073h, androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.f63071f, androidx.camera.camera2.internal.l.b(this.f63070e, androidx.camera.camera2.internal.l.c(w.b(androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f63067a) * 31, 31), 31, this.f63068c), 31, this.f63069d), 31), 31), 31, this.f63072g), 31), 31), 31), 31), 31), 31, this.f63078m), 31, this.n), 31), 31, this.p), 31, this.q), 31, this.r), 31, this.s), 31, this.t), 31, this.u);
    }

    public final long i() {
        return this.f63069d;
    }

    public final int j() {
        return this.f63067a;
    }

    public final int k() {
        return this.f63071f;
    }

    public final long l() {
        return this.u;
    }

    public final int m() {
        return this.f63074i;
    }

    public final long n() {
        return this.p;
    }

    public final long o() {
        return this.t;
    }

    public final long p() {
        return this.s;
    }

    public final int q() {
        return this.b;
    }

    public final int r() {
        return this.f63073h;
    }

    public final int s() {
        return this.o;
    }

    public final long t() {
        return this.q;
    }

    public final String toString() {
        StringBuilder sbU = w.u("TuningConfigDto(maxLongEdgePx=", ", quality=", this.f63067a, this.b, ", format=");
        k.r(this.f63069d, this.f63068c, ", maxFileSizeBytes=", sbU);
        androidx.compose.ui.unit.a.r(this.f63070e, this.f63071f, ", maxCapturesPerSession=", ", maxQueueSize=", sbU);
        androidx.camera.camera2.internal.l.C(this.f63072g, ", maxDiskBytes=", ", retentionDays=", sbU);
        androidx.camera.camera2.internal.l.B(this.f63073h, this.f63074i, ", maxUploadAttempts=", ", maxCapturesPerDay=", sbU);
        androidx.camera.camera2.internal.l.B(this.f63075j, this.f63076k, ", maxCapturesPerScreenPerDay=", ", dailyDeviceSamplingPercent=", sbU);
        h.B(sbU, this.f63077l, ", wifiOnlyUpload=", this.f63078m, ", wifiOnlyBackgroundSync=");
        h.C(sbU, this.n, ", uploadBatchSize=", this.o, ", maxUploadBatchBytes=");
        sbU.append(this.p);
        androidx.camera.camera2.internal.l.C(this.q, ", uploadFlushIntervalMs=", ", deniedScreens=", sbU);
        sbU.append(this.r);
        sbU.append(", periodicCaptureIntervalMs=");
        sbU.append(this.s);
        androidx.camera.camera2.internal.l.C(this.t, ", minCaptureIntervalMs=", ", maxShimmerDelayMs=", sbU);
        sbU.append(this.u);
        sbU.append(", enableSoftwareBitmapCopy=");
        sbU.append(this.v);
        sbU.append(")");
        return sbU.toString();
    }

    public final boolean u() {
        return this.n;
    }

    public final boolean v() {
        return this.f63078m;
    }

    public g() {
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        this.f63067a = 1080;
        this.b = 60;
        this.f63068c = "WEBP";
        this.f63069d = 30720L;
        this.f63070e = 15;
        this.f63071f = 30;
        this.f63072g = 2097152L;
        this.f63073h = 1;
        this.f63074i = 2;
        this.f63075j = 30;
        this.f63076k = 2;
        this.f63077l = 100;
        this.f63078m = true;
        this.n = true;
        this.o = 10;
        this.p = 512000L;
        this.q = 30000L;
        this.r = emptyList;
        this.s = UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
        this.t = UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
        this.u = 600L;
        this.v = false;
    }
}
