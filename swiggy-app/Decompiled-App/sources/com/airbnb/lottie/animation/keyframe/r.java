package com.airbnb.lottie.animation.keyframe;

import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f14126i;

    public r(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        super(Collections.EMPTY_LIST);
        k(jVar);
        this.f14126i = obj;
    }

    @Override // com.airbnb.lottie.animation.keyframe.e
    public final float c() {
        return 1.0f;
    }

    @Override // com.airbnb.lottie.animation.keyframe.e
    public final Object f() {
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.f14081e;
        Object obj = this.f14126i;
        float f2 = this.f14080d;
        return jVar.x(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, obj, obj, f2, f2, f2);
    }

    @Override // com.airbnb.lottie.animation.keyframe.e
    public final Object g(com.airbnb.lottie.value.a aVar, float f2) {
        return f();
    }

    @Override // com.airbnb.lottie.animation.keyframe.e
    public final void i() {
        if (this.f14081e != null) {
            super.i();
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.e
    public final void j(float f2) {
        this.f14080d = f2;
    }
}
