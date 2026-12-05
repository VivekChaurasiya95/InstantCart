package androidx.compose.foundation.shape;

/* JADX INFO: loaded from: classes.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4510a;

    public e(float f2) {
        this.f4510a = f2;
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f2 > 100.0f) {
            androidx.compose.foundation.internal.a.a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // androidx.compose.foundation.shape.a
    public final float a(long j2, androidx.compose.ui.unit.d dVar) {
        return (this.f4510a / 100.0f) * androidx.compose.ui.geometry.e.c(j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.f4510a, ((e) obj).f4510a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4510a);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f4510a, "%)", new StringBuilder("CornerSize(size = "));
    }
}
