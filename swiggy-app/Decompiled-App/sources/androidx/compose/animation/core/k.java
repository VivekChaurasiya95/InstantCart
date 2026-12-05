package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes.dex */
public final class k extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2585a;

    public k(float f2) {
        this.f2585a = f2;
    }

    @Override // androidx.compose.animation.core.o
    public final float a(int i2) {
        return i2 == 0 ? this.f2585a : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.o
    public final int b() {
        return 1;
    }

    @Override // androidx.compose.animation.core.o
    public final o c() {
        return new k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.animation.core.o
    public final void d() {
        this.f2585a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.o
    public final void e(float f2, int i2) {
        if (i2 == 0) {
            this.f2585a = f2;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof k) && ((k) obj).f2585a == this.f2585a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2585a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f2585a;
    }
}
