package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes.dex */
public final class m extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2592a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2593c;

    public m(float f2, float f3, float f4) {
        this.f2592a = f2;
        this.b = f3;
        this.f2593c = f4;
    }

    @Override // androidx.compose.animation.core.o
    public final float a(int i2) {
        if (i2 == 0) {
            return this.f2592a;
        }
        if (i2 != 1) {
            return i2 != 2 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : this.f2593c;
        }
        return this.b;
    }

    @Override // androidx.compose.animation.core.o
    public final int b() {
        return 3;
    }

    @Override // androidx.compose.animation.core.o
    public final o c() {
        return new m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.animation.core.o
    public final void d() {
        this.f2592a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f2593c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.o
    public final void e(float f2, int i2) {
        if (i2 == 0) {
            this.f2592a = f2;
        } else if (i2 == 1) {
            this.b = f2;
        } else {
            if (i2 != 2) {
                return;
            }
            this.f2593c = f2;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return mVar.f2592a == this.f2592a && mVar.b == this.b && mVar.f2593c == this.f2593c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2593c) + androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f2592a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f2592a + ", v2 = " + this.b + ", v3 = " + this.f2593c;
    }
}
