package com.airbnb.lottie.compose;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14252a;
    public final float b;

    public /* synthetic */ j(int i2) {
        this((i2 & 1) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 0.44f, 1.0f);
    }

    @Override // com.airbnb.lottie.compose.k
    public final float a(com.airbnb.lottie.j jVar) {
        jVar.getClass();
        return this.b;
    }

    @Override // com.airbnb.lottie.compose.k
    public final float b(com.airbnb.lottie.j jVar) {
        jVar.getClass();
        return this.f14252a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Float.compare(this.f14252a, jVar.f14252a) == 0 && Float.compare(this.b, jVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f14252a) * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.n("Progress(min=", this.f14252a, ", max=", this.b, ")");
    }

    public j(float f2, float f3) {
        this.f14252a = f2;
        this.b = f3;
    }
}
