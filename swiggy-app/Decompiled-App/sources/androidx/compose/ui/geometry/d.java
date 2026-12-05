package androidx.compose.ui.geometry;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6996a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f6998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7002h;

    static {
        com.bumptech.glide.d.r(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L);
    }

    public d(float f2, float f3, float f4, float f5, long j2, long j3, long j4, long j5) {
        this.f6996a = f2;
        this.b = f3;
        this.f6997c = f4;
        this.f6998d = f5;
        this.f6999e = j2;
        this.f7000f = j3;
        this.f7001g = j4;
        this.f7002h = j5;
    }

    public final float a() {
        return this.f6998d - this.b;
    }

    public final float b() {
        return this.f6997c - this.f6996a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f6996a, dVar.f6996a) == 0 && Float.compare(this.b, dVar.b) == 0 && Float.compare(this.f6997c, dVar.f6997c) == 0 && Float.compare(this.f6998d, dVar.f6998d) == 0 && in.swiggy.android.feature.logout.a.C(this.f6999e, dVar.f6999e) && in.swiggy.android.feature.logout.a.C(this.f7000f, dVar.f7000f) && in.swiggy.android.feature.logout.a.C(this.f7001g, dVar.f7001g) && in.swiggy.android.feature.logout.a.C(this.f7002h, dVar.f7002h);
    }

    public final int hashCode() {
        return Long.hashCode(this.f7002h) + l.c(l.c(l.c(a1.c(this.f6998d, a1.c(this.f6997c, a1.c(this.b, Float.hashCode(this.f6996a) * 31, 31), 31), 31), 31, this.f6999e), 31, this.f7000f), 31, this.f7001g);
    }

    public final String toString() {
        String str = in.swiggy.android.notificationkit.processors.b.N(this.f6996a) + ", " + in.swiggy.android.notificationkit.processors.b.N(this.b) + ", " + in.swiggy.android.notificationkit.processors.b.N(this.f6997c) + ", " + in.swiggy.android.notificationkit.processors.b.N(this.f6998d);
        long j2 = this.f6999e;
        long j3 = this.f7000f;
        boolean zC = in.swiggy.android.feature.logout.a.C(j2, j3);
        long j4 = this.f7001g;
        long j5 = this.f7002h;
        if (!zC || !in.swiggy.android.feature.logout.a.C(j3, j4) || !in.swiggy.android.feature.logout.a.C(j4, j5)) {
            StringBuilder sbV = w.v("RoundRect(rect=", str, ", topLeft=");
            sbV.append((Object) in.swiggy.android.feature.logout.a.l0(j2));
            sbV.append(", topRight=");
            sbV.append((Object) in.swiggy.android.feature.logout.a.l0(j3));
            sbV.append(", bottomRight=");
            sbV.append((Object) in.swiggy.android.feature.logout.a.l0(j4));
            sbV.append(", bottomLeft=");
            sbV.append((Object) in.swiggy.android.feature.logout.a.l0(j5));
            sbV.append(')');
            return sbV.toString();
        }
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i2) == Float.intBitsToFloat(i3)) {
            StringBuilder sbV2 = w.v("RoundRect(rect=", str, ", radius=");
            sbV2.append(in.swiggy.android.notificationkit.processors.b.N(Float.intBitsToFloat(i2)));
            sbV2.append(')');
            return sbV2.toString();
        }
        StringBuilder sbV3 = w.v("RoundRect(rect=", str, ", x=");
        sbV3.append(in.swiggy.android.notificationkit.processors.b.N(Float.intBitsToFloat(i2)));
        sbV3.append(", y=");
        sbV3.append(in.swiggy.android.notificationkit.processors.b.N(Float.intBitsToFloat(i3)));
        sbV3.append(')');
        return sbV3.toString();
    }
}
