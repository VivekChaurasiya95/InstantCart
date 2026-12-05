package in.swiggy.address.v5.data;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f28972a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f28973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f28976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f28977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f28978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f28979i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f28980j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f28981k;

    public /* synthetic */ c(int i2, float f2, float f3, float f4, long j2, int i3, double d2, double d3, float f5, int i4, int i5, boolean z) {
        if ((i2 & 1) == 0) {
            this.f28972a = 16.0f;
        } else {
            this.f28972a = f2;
        }
        if ((i2 & 2) == 0) {
            this.b = 16.0f;
        } else {
            this.b = f3;
        }
        if ((i2 & 4) == 0) {
            this.f28973c = 18.0f;
        } else {
            this.f28973c = f4;
        }
        if ((i2 & 8) == 0) {
            this.f28974d = 2500L;
        } else {
            this.f28974d = j2;
        }
        if ((i2 & 16) == 0) {
            this.f28975e = 1;
        } else {
            this.f28975e = i3;
        }
        if ((i2 & 32) == 0) {
            this.f28976f = 500.0d;
        } else {
            this.f28976f = d2;
        }
        if ((i2 & 64) == 0) {
            this.f28977g = 100.0d;
        } else {
            this.f28977g = d3;
        }
        if ((i2 & 128) == 0) {
            this.f28978h = 17.0f;
        } else {
            this.f28978h = f5;
        }
        if ((i2 & 256) == 0) {
            this.f28979i = 10;
        } else {
            this.f28979i = i4;
        }
        this.f28980j = (i2 & 512) == 0 ? 200 : i5;
        if ((i2 & 1024) == 0) {
            this.f28981k = true;
        } else {
            this.f28981k = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f28972a, cVar.f28972a) == 0 && Float.compare(this.b, cVar.b) == 0 && Float.compare(this.f28973c, cVar.f28973c) == 0 && this.f28974d == cVar.f28974d && this.f28975e == cVar.f28975e && Double.compare(this.f28976f, cVar.f28976f) == 0 && Double.compare(this.f28977g, cVar.f28977g) == 0 && Float.compare(this.f28978h, cVar.f28978h) == 0 && this.f28979i == cVar.f28979i && this.f28980j == cVar.f28980j && this.f28981k == cVar.f28981k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f28981k) + l.b(this.f28980j, l.b(this.f28979i, a1.c(this.f28978h, a1.b(this.f28977g, a1.b(this.f28976f, l.b(this.f28975e, l.c(a1.c(this.f28973c, a1.c(this.b, Float.hashCode(this.f28972a) * 31, 31), 31), 31, this.f28974d), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = w.t("AddressPinPageConfig(initialZoom=", this.f28972a, ", defaultZoom=", this.b, ", animateZoom=");
        sbT.append(this.f28973c);
        sbT.append(", gpsTimeout=");
        sbT.append(this.f28974d);
        sbT.append(", gpsRetryCount=");
        sbT.append(this.f28975e);
        sbT.append(", gpsAccuracy=");
        sbT.append(this.f28976f);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbT, ", inaccuracyThreshold=", this.f28977g, ", zoomInThreshold=");
        sbT.append(this.f28978h);
        sbT.append(", distanceLowerLimitThreshold=");
        sbT.append(this.f28979i);
        sbT.append(", distanceUpperLimitThreshold=");
        sbT.append(this.f28980j);
        sbT.append(", isBuildingEnabled=");
        sbT.append(this.f28981k);
        sbT.append(")");
        return sbT.toString();
    }

    public c() {
        this.f28972a = 16.0f;
        this.b = 16.0f;
        this.f28973c = 18.0f;
        this.f28974d = 2500L;
        this.f28975e = 1;
        this.f28976f = 500.0d;
        this.f28977g = 100.0d;
        this.f28978h = 17.0f;
        this.f28979i = 10;
        this.f28980j = 200;
        this.f28981k = true;
    }
}
