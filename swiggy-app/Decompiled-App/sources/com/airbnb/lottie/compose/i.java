package com.airbnb.lottie.compose;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f14251a;
    public final Integer b = null;

    public i(Integer num) {
        this.f14251a = num;
    }

    @Override // com.airbnb.lottie.compose.k
    public final float a(com.airbnb.lottie.j jVar) {
        jVar.getClass();
        Integer num = this.b;
        if (num == null) {
            return 1.0f;
        }
        return kotlin.ranges.r.c(num.intValue() / jVar.f14301m, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
    }

    @Override // com.airbnb.lottie.compose.k
    public final float b(com.airbnb.lottie.j jVar) {
        jVar.getClass();
        return kotlin.ranges.r.c(this.f14251a.intValue() / jVar.f14301m, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f14251a.equals(((i) obj).f14251a);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f14251a.hashCode() * 961);
    }

    public final String toString() {
        return "Frame(min=" + this.f14251a + ", max=null, maxInclusive=true)";
    }
}
