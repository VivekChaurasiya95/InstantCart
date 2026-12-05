package in.swiggy.klytics.swiggylytics;

import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84663a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f84664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f84665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f84666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f84667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f84668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f84669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f84670i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f84671j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f84672k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f84673l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f84674m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;

    public /* synthetic */ i(int i2, int i3, int i4, int i5, int i6, int i7, boolean z, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
        if (516191 != (i2 & 516191)) {
            a2.b(i2, 516191, g.f84662a.getDescriptor());
            throw null;
        }
        this.f84663a = i3;
        this.b = i4;
        this.f84664c = i5;
        this.f84665d = i6;
        this.f84666e = i7;
        if ((i2 & 32) == 0) {
            this.f84667f = false;
        } else {
            this.f84667f = z;
        }
        this.f84668g = i8;
        if ((i2 & 128) == 0) {
            this.f84669h = 0;
        } else {
            this.f84669h = i9;
        }
        if ((i2 & 256) == 0) {
            this.f84670i = 0;
        } else {
            this.f84670i = i10;
        }
        if ((i2 & 512) == 0) {
            this.f84671j = 0;
        } else {
            this.f84671j = i11;
        }
        if ((i2 & 1024) == 0) {
            this.f84672k = 0;
        } else {
            this.f84672k = i12;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f84673l = 0;
        } else {
            this.f84673l = i13;
        }
        if ((i2 & 4096) == 0) {
            this.f84674m = 0;
        } else {
            this.f84674m = i14;
        }
        this.n = i15;
        this.o = i16;
        this.p = i17;
        this.q = i18;
        this.r = i19;
        this.s = i20;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f84663a == iVar.f84663a && this.b == iVar.b && this.f84664c == iVar.f84664c && this.f84665d == iVar.f84665d && this.f84666e == iVar.f84666e && this.f84667f == iVar.f84667f && this.f84668g == iVar.f84668g && this.f84669h == iVar.f84669h && this.f84670i == iVar.f84670i && this.f84671j == iVar.f84671j && this.f84672k == iVar.f84672k && this.f84673l == iVar.f84673l && this.f84674m == iVar.f84674m && this.n == iVar.n && this.o == iVar.o && this.p == iVar.p && this.q == iVar.q && this.r == iVar.r && this.s == iVar.s;
    }

    public final int hashCode() {
        return Integer.hashCode(this.s) + androidx.camera.camera2.internal.l.b(this.r, androidx.camera.camera2.internal.l.b(this.q, androidx.camera.camera2.internal.l.b(this.p, androidx.camera.camera2.internal.l.b(this.o, androidx.camera.camera2.internal.l.b(this.n, androidx.camera.camera2.internal.l.b(this.f84674m, androidx.camera.camera2.internal.l.b(this.f84673l, androidx.camera.camera2.internal.l.b(this.f84672k, androidx.camera.camera2.internal.l.b(this.f84671j, androidx.camera.camera2.internal.l.b(this.f84670i, androidx.camera.camera2.internal.l.b(this.f84669h, androidx.camera.camera2.internal.l.b(this.f84668g, w.c(androidx.camera.camera2.internal.l.b(this.f84666e, androidx.camera.camera2.internal.l.b(this.f84665d, androidx.camera.camera2.internal.l.b(this.f84664c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f84663a) * 31, 31), 31), 31), 31), 31, this.f84667f), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GlobalConfig(batchSize=");
        sb.append(this.f84663a);
        sb.append(", realTimeBatchSize=");
        sb.append(this.b);
        sb.append(", backgroundBatchSize=");
        sb.append(this.f84664c);
        sb.append(", retryTimes=");
        sb.append(this.f84665d);
        sb.append(", timeoutInMs=");
        sb.append(this.f84666e);
        sb.append(", logFailure=");
        sb.append(this.f84667f);
        sb.append(", maxEventPersistLimit=");
        sb.append(this.f84668g);
        sb.append(", networkTypeRestriction=");
        sb.append(this.f84669h);
        sb.append(", beaconDurationInMs=");
        sb.append(this.f84670i);
        sb.append(", earlyBackgroundServiceInMs=");
        sb.append(this.f84671j);
        sb.append(", earlyBackgroundServiceFlexInMs=");
        sb.append(this.f84672k);
        sb.append(", lateBackgroundServiceInMs=");
        sb.append(this.f84673l);
        sb.append(", lateBackgroundServiceFlexInMs=");
        sb.append(this.f84674m);
        sb.append(", eventsDebounceTimeInMs=");
        sb.append(this.n);
        sb.append(", batchWaitTimeInMs=");
        sb.append(this.o);
        sb.append(", maxRealTimeLiable=");
        sb.append(this.p);
        sb.append(", maxNonRealTimeLiable=");
        sb.append(this.q);
        sb.append(", minimumBatteryToDispatchEvents=");
        sb.append(this.r);
        sb.append(", blockNonRealTimeEvents=");
        return w.o(sb, this.s, ')');
    }
}
