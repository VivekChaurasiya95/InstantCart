package androidx.compose.ui.geometry;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f6988a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    public float b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6989c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f6990d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    public final void a(float f2, float f3, float f4, float f5) {
        this.f6988a = Math.max(f2, this.f6988a);
        this.b = Math.max(f3, this.b);
        this.f6989c = Math.min(f4, this.f6989c);
        this.f6990d = Math.min(f5, this.f6990d);
    }

    public final boolean b() {
        return (this.f6988a >= this.f6989c) | (this.b >= this.f6990d);
    }

    public final void c(long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        this.f6988a += fIntBitsToFloat;
        this.b += fIntBitsToFloat2;
        this.f6989c += fIntBitsToFloat;
        this.f6990d += fIntBitsToFloat2;
    }

    public final String toString() {
        return "MutableRect(" + in.swiggy.android.notificationkit.processors.b.N(this.f6988a) + ", " + in.swiggy.android.notificationkit.processors.b.N(this.b) + ", " + in.swiggy.android.notificationkit.processors.b.N(this.f6989c) + ", " + in.swiggy.android.notificationkit.processors.b.N(this.f6990d) + ')';
    }
}
