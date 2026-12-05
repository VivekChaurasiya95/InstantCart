package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes.dex */
public final class n extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2596a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2598d;

    public n(float f2, float f3, float f4, float f5) {
        this.f2596a = f2;
        this.b = f3;
        this.f2597c = f4;
        this.f2598d = f5;
    }

    @Override // androidx.compose.animation.core.o
    public final float a(int i2) {
        if (i2 == 0) {
            return this.f2596a;
        }
        if (i2 == 1) {
            return this.b;
        }
        if (i2 != 2) {
            return i2 != 3 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : this.f2598d;
        }
        return this.f2597c;
    }

    @Override // androidx.compose.animation.core.o
    public final int b() {
        return 4;
    }

    @Override // androidx.compose.animation.core.o
    public final o c() {
        return new n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.animation.core.o
    public final void d() {
        this.f2596a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f2597c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f2598d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.o
    public final void e(float f2, int i2) {
        if (i2 == 0) {
            this.f2596a = f2;
            return;
        }
        if (i2 == 1) {
            this.b = f2;
        } else if (i2 == 2) {
            this.f2597c = f2;
        } else {
            if (i2 != 3) {
                return;
            }
            this.f2598d = f2;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return nVar.f2596a == this.f2596a && nVar.b == this.b && nVar.f2597c == this.f2597c && nVar.f2598d == this.f2598d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2598d) + androidx.appcompat.widget.a1.c(this.f2597c, androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f2596a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f2596a + ", v2 = " + this.b + ", v3 = " + this.f2597c + ", v4 = " + this.f2598d;
    }
}
