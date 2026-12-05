package com.caverock.androidsvg;

import androidx.camera.camera2.internal.t2;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.airbnb.lottie.animation.content.c f15802a = null;
    public t2 b = null;

    public final void a(String str) {
        m mVar = new m(CSSParser$MediaType.screen, CSSParser$Source.RenderOptions);
        c cVar = new c(str);
        cVar.y();
        this.f15802a = mVar.e(cVar);
    }

    public final boolean b() {
        return this.b != null;
    }

    public final void c(float f2, float f3) {
        this.b = new t2(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, f3);
    }
}
