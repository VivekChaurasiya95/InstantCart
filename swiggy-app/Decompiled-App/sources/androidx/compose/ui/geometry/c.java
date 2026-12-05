package androidx.compose.ui.geometry;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f6992e = new c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6993a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f6995d;

    public c(float f2, float f3, float f4, float f5) {
        this.f6993a = f2;
        this.b = f3;
        this.f6994c = f4;
        this.f6995d = f5;
    }

    public final boolean a(long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (fIntBitsToFloat >= this.f6993a) & (fIntBitsToFloat < this.f6994c) & (fIntBitsToFloat2 >= this.b) & (fIntBitsToFloat2 < this.f6995d);
    }

    public final long b() {
        float f2 = this.f6994c;
        float f3 = this.f6993a;
        float fA = l.a(f2, f3, 2.0f, f3);
        float f4 = this.b;
        float fA2 = l.a(this.f6995d, f4, 2.0f, f4);
        return (((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fA2)) & 4294967295L);
    }

    public final long c() {
        float f2 = this.f6994c - this.f6993a;
        return (((long) Float.floatToRawIntBits(this.f6995d - this.b)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public final long d() {
        return (((long) Float.floatToRawIntBits(this.f6993a)) << 32) | (((long) Float.floatToRawIntBits(this.b)) & 4294967295L);
    }

    public final c e(c cVar) {
        return new c(Math.max(this.f6993a, cVar.f6993a), Math.max(this.b, cVar.b), Math.min(this.f6994c, cVar.f6994c), Math.min(this.f6995d, cVar.f6995d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f6993a, cVar.f6993a) == 0 && Float.compare(this.b, cVar.b) == 0 && Float.compare(this.f6994c, cVar.f6994c) == 0 && Float.compare(this.f6995d, cVar.f6995d) == 0;
    }

    public final boolean f() {
        return (this.f6993a >= this.f6994c) | (this.b >= this.f6995d);
    }

    public final boolean g(c cVar) {
        return (this.f6993a < cVar.f6994c) & (cVar.f6993a < this.f6994c) & (this.b < cVar.f6995d) & (cVar.b < this.f6995d);
    }

    public final c h(float f2, float f3) {
        return new c(this.f6993a + f2, this.b + f3, this.f6994c + f2, this.f6995d + f3);
    }

    public final int hashCode() {
        return Float.hashCode(this.f6995d) + a1.c(this.f6994c, a1.c(this.b, Float.hashCode(this.f6993a) * 31, 31), 31);
    }

    public final c i(long j2) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        return new c(Float.intBitsToFloat(i2) + this.f6993a, Float.intBitsToFloat(i3) + this.b, Float.intBitsToFloat(i2) + this.f6994c, Float.intBitsToFloat(i3) + this.f6995d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + in.swiggy.android.notificationkit.processors.b.N(this.f6993a) + ", " + in.swiggy.android.notificationkit.processors.b.N(this.b) + ", " + in.swiggy.android.notificationkit.processors.b.N(this.f6994c) + ", " + in.swiggy.android.notificationkit.processors.b.N(this.f6995d) + ')';
    }
}
