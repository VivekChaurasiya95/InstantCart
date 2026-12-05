package in.swiggy.android.widget.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f69955d = new s(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f69956a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f69957c;

    public s(float f2, float f3, boolean z) {
        this.f69956a = z;
        this.b = f2;
        this.f69957c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f69956a == sVar.f69956a && Float.compare(this.b, sVar.b) == 0 && Float.compare(this.f69957c, sVar.f69957c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f69957c) + androidx.appcompat.widget.a1.c(this.b, Boolean.hashCode(this.f69956a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageParallax(enabled=");
        sb.append(this.f69956a);
        sb.append(", translationXPx=");
        sb.append(this.b);
        sb.append(", scale=");
        return androidx.activity.a.h(this.f69957c, ")", sb);
    }
}
