package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes.dex */
public final class l extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2590a;
    public float b;

    public l(float f2, float f3) {
        this.f2590a = f2;
        this.b = f3;
    }

    @Override // androidx.compose.animation.core.o
    public final float a(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : this.b;
        }
        return this.f2590a;
    }

    @Override // androidx.compose.animation.core.o
    public final int b() {
        return 2;
    }

    @Override // androidx.compose.animation.core.o
    public final o c() {
        return new l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.animation.core.o
    public final void d() {
        this.f2590a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.o
    public final void e(float f2, int i2) {
        if (i2 == 0) {
            this.f2590a = f2;
        } else {
            if (i2 != 1) {
                return;
            }
            this.b = f2;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return lVar.f2590a == this.f2590a && lVar.b == this.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f2590a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f2590a + ", v2 = " + this.b;
    }
}
