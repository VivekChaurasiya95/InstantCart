package androidx.core.widget;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10044a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10051i;

    public final float a(long j2) {
        long j3 = this.f10047e;
        if (j2 < j3) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        long j4 = this.f10049g;
        if (j4 < 0 || j2 < j4) {
            return e.b((j2 - j3) / this.f10044a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * 0.5f;
        }
        float f2 = this.f10050h;
        return (e.b((j2 - j4) / this.f10051i, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * f2) + (1.0f - f2);
    }
}
